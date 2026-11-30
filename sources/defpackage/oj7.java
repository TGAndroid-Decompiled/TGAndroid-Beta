package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class oj7 extends lj7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public oj7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        fac facVar = new fac(Executors.callable(runnable, null));
        return new mj7(facVar, this.b.schedule(facVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nj7 nj7Var = new nj7(runnable);
        return new mj7(nj7Var, this.b.scheduleAtFixedRate(nj7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nj7 nj7Var = new nj7(runnable);
        return new mj7(nj7Var, this.b.scheduleWithFixedDelay(nj7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        fac facVar = new fac(callable);
        return new mj7(facVar, this.b.schedule(facVar, j, timeUnit));
    }
}
