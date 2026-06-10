import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[][] grid = {
            {10, 20, 30, 40, 50},
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 25},
            {100, 50, 40, 50, 20}
        };

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] moves = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        int total = 0;

        for (int[] move : moves) {
            int newRow = row + move[0];
            int newCol = col + move[1];

            if (newRow >= 0 && newRow < grid.length &&
                newCol >= 0 && newCol < grid[0].length) {

                total += grid[newRow][newCol];
            }
        }

        System.out.println(total);
    }
}
