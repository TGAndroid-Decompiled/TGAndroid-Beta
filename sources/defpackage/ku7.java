package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ku7 extends hu7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public ku7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        fqc fqcVar = new fqc(Executors.callable(runnable, null));
        return new iu7(fqcVar, this.b.schedule(fqcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ju7 ju7Var = new ju7(runnable);
        return new iu7(ju7Var, this.b.scheduleAtFixedRate(ju7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ju7 ju7Var = new ju7(runnable);
        return new iu7(ju7Var, this.b.scheduleWithFixedDelay(ju7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        fqc fqcVar = new fqc(callable);
        return new iu7(fqcVar, this.b.schedule(fqcVar, j, timeUnit));
    }
}
