package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ok7 extends lk7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public ok7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        hbc hbcVar = new hbc(Executors.callable(runnable, null));
        return new mk7(hbcVar, this.b.schedule(hbcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nk7 nk7Var = new nk7(runnable);
        return new mk7(nk7Var, this.b.scheduleAtFixedRate(nk7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nk7 nk7Var = new nk7(runnable);
        return new mk7(nk7Var, this.b.scheduleWithFixedDelay(nk7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        hbc hbcVar = new hbc(callable);
        return new mk7(hbcVar, this.b.schedule(hbcVar, j, timeUnit));
    }
}
