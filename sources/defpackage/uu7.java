package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class uu7 extends ru7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public uu7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        sae saeVar = new sae(Executors.callable(runnable, null));
        return new su7(saeVar, this.b.schedule(saeVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tu7 tu7Var = new tu7(runnable);
        return new su7(tu7Var, this.b.scheduleAtFixedRate(tu7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tu7 tu7Var = new tu7(runnable);
        return new su7(tu7Var, this.b.scheduleWithFixedDelay(tu7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        sae saeVar = new sae(callable);
        return new su7(saeVar, this.b.schedule(saeVar, j, timeUnit));
    }
}
