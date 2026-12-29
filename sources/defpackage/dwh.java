package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
public abstract class dwh {
    public static to7 a(ExecutorService executorService) {
        if (executorService instanceof to7) {
            return (to7) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            return new wo7((ScheduledExecutorService) executorService);
        }
        return new to7(executorService);
    }
}
