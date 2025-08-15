package TrainReservationSystem.java;

import java.util.*;

class Train {
    int trainNo;
    String name;
    String from;
    String to;
    Map<String, Integer> seats; // Seat Class -> Available Seats
    Map<String, Double> fares; // Seat Class -> Fare per seat
    List<Booking> bookings;

    public Train(int trainNo, String name, String from, String to, int sleeper, int ac, int general) {
        this.trainNo = trainNo;
        this.name = name;
        this.from = from;
        this.to = to;
        seats = new HashMap<>();
        fares = new HashMap<>();
        seats.put("Sleeper", sleeper);
        seats.put("AC", ac);
        seats.put("General", general);
        fares.put("Sleeper", 300.0);
        fares.put("AC", 800.0);
        fares.put("General", 150.0);
        bookings = new ArrayList<>();
    }

    public void displayInfo() {
        System.out.println(trainNo + " | " + name + " | " + from + " -> " + to +
                " | Sleeper: " + seats.get("Sleeper") + " | AC: " + seats.get("AC") +
                " | General: " + seats.get("General"));
    }

    public boolean bookTickets(String passengerName, String seatClass, int count) {
        if (seats.get(seatClass) >= count) {
            seats.put(seatClass, seats.get(seatClass) - count);
            double totalFare = fares.get(seatClass) * count;
            String pnr = "PNR" + new Random().nextInt(100000);
            bookings.add(new Booking(passengerName, seatClass, count, totalFare, pnr));
            System.out.println("Booking successful! PNR: " + pnr + ", Total Fare: Rs." + totalFare);
            return true;
        } else {
            System.out.println("Not enough seats available in " + seatClass);
            return false;
        }
    }

    public void cancelBooking(String pnr) {
        Booking toCancel = null;
        for (Booking b : bookings) {
            if (b.pnr.equals(pnr)) {
                toCancel = b;
                break;
            }
        }
        if (toCancel != null) {
            seats.put(toCancel.seatClass, seats.get(toCancel.seatClass) + toCancel.count);
            bookings.remove(toCancel);
            System.out.println("Booking with PNR " + pnr + " has been cancelled.");
        } else {
            System.out.println("PNR not found.");
        }
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings for this train yet.");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }
}

class Booking {
    String passengerName;
    String seatClass;
    int count;
    double totalFare;
    String pnr;

    public Booking(String passengerName, String seatClass, int count, double totalFare, String pnr) {
        this.passengerName = passengerName;
        this.seatClass = seatClass;
        this.count = count;
        this.totalFare = totalFare;
        this.pnr = pnr;
    }

    public String toString() {
        return "PNR: " + pnr + " | Name: " + passengerName + " | Class: " + seatClass +
                " | Seats: " + count + " | Fare: Rs." + totalFare;
    }
}

public class TrainReservationSystem {
    static List<Train> trains = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Adding some trains
        trains.add(new Train(101, "Chennai Express", "Chennai", "Mumbai", 5, 3, 10));
        trains.add(new Train(102, "Shatabdi Express", "Delhi", "Bhopal", 4, 4, 8));
        trains.add(new Train(103, "Duronto Express", "Kolkata", "Delhi", 3, 2, 6));

        while (true) {
            System.out.println("\n===== Train Reservation System =====");
            System.out.println("1. View All Trains");
            System.out.println("2. Search Train by Name/Destination");
            System.out.println("3. Book Tickets");
            System.out.println("4. Cancel Booking");
            System.out.println("5. View Bookings for a Train");
            System.out.println("6. Admin - Add New Train");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAllTrains();
                    break;
                case 2:
                    searchTrain();
                    break;
                case 3:
                    bookTickets();
                    break;
                case 4:
                    cancelBooking();
                    break;
                case 5:
                    viewBookings();
                    break;
                case 6:
                    addTrain();
                    break;
                case 7:
                    System.out.println("Thank you for using the Train Reservation System!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void viewAllTrains() {
        for (Train t : trains) {
            t.displayInfo();
        }
    }

    static void searchTrain() {
        System.out.print("Enter Train Name or Destination: ");
        String search = sc.nextLine().toLowerCase();
        boolean found = false;
        for (Train t : trains) {
            if (t.name.toLowerCase().contains(search) ||
                    t.from.toLowerCase().contains(search) ||
                    t.to.toLowerCase().contains(search)) {
                t.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No matching trains found.");
    }

    static void bookTickets() {
        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine();
        Train selected = null;
        for (Train t : trains) {
            if (t.trainNo == trainNo) {
                selected = t;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Train not found!");
            return;
        }
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Seat Class (Sleeper/AC/General): ");
        String seatClass = sc.nextLine();
        System.out.print("Enter Number of Seats: ");
        int count = sc.nextInt();
        selected.bookTickets(name, seatClass, count);
    }

    static void cancelBooking() {
        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine();
        Train selected = null;
        for (Train t : trains) {
            if (t.trainNo == trainNo) {
                selected = t;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Train not found!");
            return;
        }
        System.out.print("Enter PNR to Cancel: ");
        String pnr = sc.nextLine();
        selected.cancelBooking(pnr);
    }

    static void viewBookings() {
        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine();
        for (Train t : trains) {
            if (t.trainNo == trainNo) {
                t.viewBookings();
                return;
            }
        }
        System.out.println("Train not found!");
    }

    static void addTrain() {
        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Train Name: ");
        String name = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();
        System.out.print("Sleeper Seats: ");
        int sleeper = sc.nextInt();
        System.out.print("AC Seats: ");
        int ac = sc.nextInt();
        System.out.print("General Seats: ");
        int general = sc.nextInt();
        trains.add(new Train(trainNo, name, from, to, sleeper, ac, general));
        System.out.println("Train added successfully!");
    }
}
