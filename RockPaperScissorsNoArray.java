
    import java.util.Random;
import java.util.Scanner;

public class RockPaperScissorsNoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Welcome to Rock Paper Scissors!");

        while (true) {
            System.out.println("Enter your choice (rock, paper, scissors) or 'exit' to quit:");
            String userChoice = sc.nextLine().trim().toLowerCase();

            if (userChoice.equals("exit")) {
                System.out.println("Thanks for playing!");
                sc.close();
                return;
            }

            if (!userChoice.equals("rock") && !userChoice.equals("paper") && !userChoice.equals("scissors")) {
                System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
                continue;
            }

            // Generate computer choice
            String computerChoice;
            int compRand = rand.nextInt(3);
            if (compRand == 0) {
                computerChoice = "rock";
            } else if (compRand == 1) {
                computerChoice = "paper";
            } else {
                computerChoice = "scissors";
            }

            System.out.println("Computer chose: " + computerChoice);

            // Determine winner
            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            } else if (
                (userChoice.equals("rock")     && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper")    && computerChoice.equals("rock"))     ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"))
            ) {
                System.out.println("You win!");
            } else {
                System.out.println("Computer wins!");
            }

            System.out.println();
        }
    }
}
    

