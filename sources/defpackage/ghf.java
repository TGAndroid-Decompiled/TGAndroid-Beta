package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class ghf {
    public static hu7 a(ExecutorService executorService) {
        if (executorService instanceof hu7) {
            return (hu7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new ku7((ScheduledExecutorService) executorService);
        }
        return new hu7(executorService);
    }
}
