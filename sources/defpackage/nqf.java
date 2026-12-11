package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class nqf extends aqf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public nqf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        rqf rqfVar = new rqf(Executors.callable(runnable, null));
        return new cqf(rqfVar, this.b.schedule(rqfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mqf mqfVar = new mqf(runnable);
        return new cqf(mqfVar, this.b.scheduleAtFixedRate(mqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mqf mqfVar = new mqf(runnable);
        return new cqf(mqfVar, this.b.scheduleWithFixedDelay(mqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        rqf rqfVar = new rqf(callable);
        return new cqf(rqfVar, this.b.schedule(rqfVar, j, timeUnit));
    }
}
