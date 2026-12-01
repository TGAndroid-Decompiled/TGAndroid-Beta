package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class enf extends rmf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public enf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        inf infVar = new inf(Executors.callable(runnable, null));
        return new tmf(infVar, this.b.schedule(infVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        dnf dnfVar = new dnf(runnable);
        return new tmf(dnfVar, this.b.scheduleAtFixedRate(dnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        dnf dnfVar = new dnf(runnable);
        return new tmf(dnfVar, this.b.scheduleWithFixedDelay(dnfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        inf infVar = new inf(callable);
        return new tmf(infVar, this.b.schedule(infVar, j, timeUnit));
    }
}
