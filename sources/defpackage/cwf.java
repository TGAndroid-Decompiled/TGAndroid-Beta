package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class cwf extends pvf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public cwf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        gwf gwfVar = new gwf(Executors.callable(runnable, null));
        return new rvf(gwfVar, this.b.schedule(gwfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        bwf bwfVar = new bwf(runnable);
        return new rvf(bwfVar, this.b.scheduleAtFixedRate(bwfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        bwf bwfVar = new bwf(runnable);
        return new rvf(bwfVar, this.b.scheduleWithFixedDelay(bwfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        gwf gwfVar = new gwf(callable);
        return new rvf(gwfVar, this.b.schedule(gwfVar, j, timeUnit));
    }
}
