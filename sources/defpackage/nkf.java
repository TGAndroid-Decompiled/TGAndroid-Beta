package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class nkf extends akf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public nkf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        rkf rkfVar = new rkf(Executors.callable(runnable, null));
        return new ckf(rkfVar, this.b.schedule(rkfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mkf mkfVar = new mkf(runnable);
        return new ckf(mkfVar, this.b.scheduleAtFixedRate(mkfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mkf mkfVar = new mkf(runnable);
        return new ckf(mkfVar, this.b.scheduleWithFixedDelay(mkfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        rkf rkfVar = new rkf(callable);
        return new ckf(rkfVar, this.b.schedule(rkfVar, j, timeUnit));
    }
}
