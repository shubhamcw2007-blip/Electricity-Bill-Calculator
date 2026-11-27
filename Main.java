import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        String consumerNumber;
        int units;
        double bill = 0;

        System.out.println("==================================");
        System.out.println("     ELECTRICITY BILL CALCULATOR");
        System.out.println("==================================");

        // Customer Details
        System.out.print("Enter Customer Name: ");
        name = sc.nextLine();

        System.out.print("Enter Consumer Number: ");
        consumerNumber = sc.nextLine();

        System.out.print("Enter Units Consumed: ");

        if (!sc.hasNextInt()) {
            System.out.println("Error: Please enter valid units!");
            sc.close();
            return;
        }

        units = sc.nextInt();

        if (units < 0) {
            System.out.println("Error: Units cannot be negative!");
            sc.close();
            return;
        }

        // Electricity Bill Calculation

        if (units <= 100) {
            bill = units * 3;
        }
        else if (units <= 200) {
            bill = (100 * 3) + (units - 100) * 5;
        }
        else {
            bill = (100 * 3) + (100 * 5)
                    + (units - 200) * 8;
        }

        // Display Electricity Bill

        System.out.println("\n==================================");
        System.out.println("        ELECTRICITY BILL");
        System.out.println("==================================");

        System.out.println("Customer Name   : " + name);
        System.out.println("Consumer Number : " + consumerNumber);
        System.out.println("Units Consumed  : " + units);

        System.out.println("----------------------------------");

        System.out.printf("Total Bill      : Rs. %.2f%n", bill);

        System.out.println("==================================");

        sc.close();
    }
}