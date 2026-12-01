package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class inf extends vmf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public inf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        mnf mnfVar = new mnf(Executors.callable(runnable, null));
        return new xmf(mnfVar, this.b.schedule(mnfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hnf hnfVar = new hnf(runnable);
        return new xmf(hnfVar, this.b.scheduleAtFixedRate(hnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hnf hnfVar = new hnf(runnable);
        return new xmf(hnfVar, this.b.scheduleWithFixedDelay(hnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        mnf mnfVar = new mnf(callable);
        return new xmf(mnfVar, this.b.schedule(mnfVar, j, timeUnit));
    }
}
