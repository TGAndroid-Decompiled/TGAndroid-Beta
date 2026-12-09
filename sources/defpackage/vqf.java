package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class vqf extends iqf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public vqf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        zqf zqfVar = new zqf(Executors.callable(runnable, null));
        return new kqf(zqfVar, this.b.schedule(zqfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        uqf uqfVar = new uqf(runnable);
        return new kqf(uqfVar, this.b.scheduleAtFixedRate(uqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        uqf uqfVar = new uqf(runnable);
        return new kqf(uqfVar, this.b.scheduleWithFixedDelay(uqfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        zqf zqfVar = new zqf(callable);
        return new kqf(zqfVar, this.b.schedule(zqfVar, j, timeUnit));
    }
}
