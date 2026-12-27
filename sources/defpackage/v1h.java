package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class v1h {
    public static ru7 a(ExecutorService executorService) {
        if (executorService instanceof ru7) {
            return (ru7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new uu7((ScheduledExecutorService) executorService);
        }
        return new ru7(executorService);
    }
}
