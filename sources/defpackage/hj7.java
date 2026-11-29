package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hj7 extends ej7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public hj7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        j9c j9cVar = new j9c(Executors.callable(runnable, null));
        return new fj7(j9cVar, this.b.schedule(j9cVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gj7 gj7Var = new gj7(runnable);
        return new fj7(gj7Var, this.b.scheduleAtFixedRate(gj7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gj7 gj7Var = new gj7(runnable);
        return new fj7(gj7Var, this.b.scheduleWithFixedDelay(gj7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        j9c j9cVar = new j9c(callable);
        return new fj7(j9cVar, this.b.schedule(j9cVar, j, timeUnit));
    }
}
