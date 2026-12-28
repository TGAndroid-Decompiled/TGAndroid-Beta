package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class msh {
    public static on7 a(ExecutorService executorService) {
        if (executorService instanceof on7) {
            return (on7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new rn7((ScheduledExecutorService) executorService);
        }
        return new on7(executorService);
    }
}
