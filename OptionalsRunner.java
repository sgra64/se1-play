package optionals;

import java.util.Map;
import java.util.Optional;

import runtimeSE.Runner;
import runtimeSE.Runner.Accessors;
import runtimeSE.RuntimeSE;

/**
 * Class to demonstrate an {@code 'Optional<T>'} example.
 */
@Accessors(priority=1)
public class OptionalsRunner implements Runner {

    class Articles {
        final Map<String, Integer> prices;
            Articles(Map<String, Integer> prices) {
            this.prices = prices;
        }
        Integer getPrice(String article) {
            return prices.get(article);
        }
        Optional<Integer> getPriceOptional(String article) {
            return Optional.ofNullable(prices.get(article));
        }
    }

    private final Articles articles = new Articles(Map.of("Tasse", 999, "Kanne", 1999, "Becher", 749));


    /**
     * Method invoked by the runtime. Application code starts here.
     * @param runtime reference to the runtime singleton instance ({@link RuntimeSE}).
     * @param args arguments passed from the command line.
     */
    @Override
    public void run(RuntimeSE arg0, String[] args) {
        for(var arg : args) {
            runDemoOptionalFunctional(arg);
        }
    }

    /**
     * Run the demo using {@code Optional<>} and a functional style,
     * see section 4.3.4 in the slide deck.
     */
    private void runDemoOptionalFunctional(String article) {
        // 
        String answer = articles.getPriceOptional(article) // Optional‐methods: map(), orElse() yield the correct result
            .map(p -> String.format("Der Preis für %s ist: %d", article, p))
            .orElse(String.format("Der Artikel %s konnte nicht gefunden werden", article));
        //
        System.out.println(answer);
    }
}
