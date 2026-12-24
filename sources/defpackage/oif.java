package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class oif {
    public static vu7 a(ExecutorService executorService) {
        if (executorService instanceof vu7) {
            return (vu7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new yu7((ScheduledExecutorService) executorService);
        }
        return new vu7(executorService);
    }
}
