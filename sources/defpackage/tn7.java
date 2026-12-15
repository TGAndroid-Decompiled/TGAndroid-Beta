package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class tn7 extends qn7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public tn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        rgc rgcVar = new rgc(Executors.callable(runnable, null));
        return new rn7(rgcVar, this.b.schedule(rgcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sn7 sn7Var = new sn7(runnable);
        return new rn7(sn7Var, this.b.scheduleAtFixedRate(sn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sn7 sn7Var = new sn7(runnable);
        return new rn7(sn7Var, this.b.scheduleWithFixedDelay(sn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        rgc rgcVar = new rgc(callable);
        return new rn7(rgcVar, this.b.schedule(rgcVar, j, timeUnit));
    }
}
