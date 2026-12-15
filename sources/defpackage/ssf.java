package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ssf extends fsf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public ssf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        wsf wsfVar = new wsf(Executors.callable(runnable, null));
        return new hsf(wsfVar, this.b.schedule(wsfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rsf rsfVar = new rsf(runnable);
        return new hsf(rsfVar, this.b.scheduleAtFixedRate(rsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        rsf rsfVar = new rsf(runnable);
        return new hsf(rsfVar, this.b.scheduleWithFixedDelay(rsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        wsf wsfVar = new wsf(callable);
        return new hsf(wsfVar, this.b.schedule(wsfVar, j, timeUnit));
    }
}
