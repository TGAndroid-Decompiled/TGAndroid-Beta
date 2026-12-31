package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class j4i {
    public static nk7 a(ExecutorService executorService) {
        if (executorService instanceof nk7) {
            return (nk7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new qk7((ScheduledExecutorService) executorService);
        }
        return new nk7(executorService);
    }
}
