package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class cqf extends ppf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public cqf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        gqf gqfVar = new gqf(Executors.callable(runnable, null));
        return new rpf(gqfVar, this.b.schedule(gqfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        bqf bqfVar = new bqf(runnable);
        return new rpf(bqfVar, this.b.scheduleAtFixedRate(bqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        bqf bqfVar = new bqf(runnable);
        return new rpf(bqfVar, this.b.scheduleWithFixedDelay(bqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        gqf gqfVar = new gqf(callable);
        return new rpf(gqfVar, this.b.schedule(gqfVar, j, timeUnit));
    }
}
