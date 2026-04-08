class Printer {

    // Single instance
    private static Printer instance;

    // Private constructor
    private Printer() {
        System.out.println("Printer Initialized");
    }

    // Method to get instance
    public static Printer getInstance() {
        if (instance == null) {
            instance = new Printer();
        }
        return instance;
    }

    // Print method
    public void print(String doc) {
        System.out.println("Printing: " + doc);
    }
}

public class Main {
    public static void main(String[] args) {

        Printer p1 = Printer.getInstance();
        Printer p2 = Printer.getInstance();

        p1.print("Student Assignment");
        p2.print("Lab Report");

        // Check same instance
        if (p1 == p2) {
            System.out.println("Same Printer Instance Used");
        }
    }
}
