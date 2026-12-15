package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class sn7 extends pn7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public sn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        pgc pgcVar = new pgc(Executors.callable(runnable, null));
        return new qn7(pgcVar, this.b.schedule(pgcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rn7 rn7Var = new rn7(runnable);
        return new qn7(rn7Var, this.b.scheduleAtFixedRate(rn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rn7 rn7Var = new rn7(runnable);
        return new qn7(rn7Var, this.b.scheduleWithFixedDelay(rn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        pgc pgcVar = new pgc(callable);
        return new qn7(pgcVar, this.b.schedule(pgcVar, j, timeUnit));
    }
}
