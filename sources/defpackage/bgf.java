package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class bgf {
    public static jt7 a(ExecutorService executorService) {
        if (executorService instanceof jt7) {
            return (jt7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new mt7((ScheduledExecutorService) executorService);
        }
        return new jt7(executorService);
    }
}
