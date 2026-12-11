package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class sm7 extends pm7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public sm7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        pec pecVar = new pec(Executors.callable(runnable, null));
        return new qm7(pecVar, this.b.schedule(pecVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rm7 rm7Var = new rm7(runnable);
        return new qm7(rm7Var, this.b.scheduleAtFixedRate(rm7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rm7 rm7Var = new rm7(runnable);
        return new qm7(rm7Var, this.b.scheduleWithFixedDelay(rm7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        pec pecVar = new pec(callable);
        return new qm7(pecVar, this.b.schedule(pecVar, j, timeUnit));
    }
}
