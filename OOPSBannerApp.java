import java.util.HashMap;

public class OOPSBannerApp {

    static HashMap<Character, String[]> patternMap = new HashMap<>();

    public static void main(String[] args) {
        initializePatterns();
        String word = "OOPS";
        renderBanner(word);
    }

    public static void initializePatterns() {

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });
    }

    public static void renderBanner(String word) {

        int height = 5;

        for (int row = 0; row < height; row++) {

            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    System.out.print(pattern[row] + "  ");
                }

            }

            System.out.println();
        }
    }
}