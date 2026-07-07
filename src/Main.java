import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        boolean playAgain = true;

        System.out.println("Craps Game Initialized!");

        while (playAgain) {
            System.out.println("\n--- New Game Started ---");


            int die1 = rnd.nextInt(6)+1;
            int die2 = rnd.nextInt(6)+1;
            int sum = die1 + die2;

            System.out.printf("~ Initial Roll ~ \nDie 1: %d\nDie 2: %d\nSum: %d%n", die1, die2, sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("~ Crapped out! (You lost) ~");
            } else if (sum == 7 || sum == 11) {
                System.out.println("~ Natural! (You won) ~");
            } else {
                int point = sum;
                System.out.printf("The sum %d is now the point.\n%n", point);
                boolean pointPhaseActive = true;
                String textVariable = "Secondary";

                while (pointPhaseActive) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.printf("~ %s Roll ~ \nDie 1: %d\nDie 2: %d\nSum: %d%n", textVariable, die1, die2, sum);

                    if (sum == point) {
                        System.out.println("Made point! (You won)");
                        pointPhaseActive = false;
                    } else if (sum == 7) {
                        System.out.println("Got a seven... (You lost)");
                        pointPhaseActive = false;
                    } else {
                        System.out.println("Trying for point...\n");
                        textVariable = "Extra";
                    }
                }
            }

            // Prompt user to play again
            System.out.print("Do you want to play again? (y/n): ");
            String response = in.nextLine().trim().toLowerCase();
            if (!response.equals("y") && !response.equals("yes")) {
                playAgain = false;
            }
        }

        System.out.println("Thank you for playing!");
        in.close();
    }
}