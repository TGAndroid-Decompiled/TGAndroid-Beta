package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hnf extends umf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public hnf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        lnf lnfVar = new lnf(Executors.callable(runnable, null));
        return new wmf(lnfVar, this.b.schedule(lnfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gnf gnfVar = new gnf(runnable);
        return new wmf(gnfVar, this.b.scheduleAtFixedRate(gnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gnf gnfVar = new gnf(runnable);
        return new wmf(gnfVar, this.b.scheduleWithFixedDelay(gnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        lnf lnfVar = new lnf(callable);
        return new wmf(lnfVar, this.b.schedule(lnfVar, j, timeUnit));
    }
}
