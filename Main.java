import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int k = 6;

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int minLen = Integer.MAX_VALUE;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (map.containsKey(prefixSum - k)) {
                minLen = Math.min(minLen,
                                  i - map.get(prefixSum - k));
            }

            // store latest index
            map.put(prefixSum, i);
        }

        System.out.println(
            minLen == Integer.MAX_VALUE ? -1 : minLen
        );
    }
}