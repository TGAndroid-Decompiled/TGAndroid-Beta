package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hof extends unf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public hof(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        lof lofVar = new lof(Executors.callable(runnable, null));
        return new wnf(lofVar, this.b.schedule(lofVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gof gofVar = new gof(runnable);
        return new wnf(gofVar, this.b.scheduleAtFixedRate(gofVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gof gofVar = new gof(runnable);
        return new wnf(gofVar, this.b.scheduleWithFixedDelay(gofVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        lof lofVar = new lof(callable);
        return new wnf(lofVar, this.b.schedule(lofVar, j, timeUnit));
    }
}
