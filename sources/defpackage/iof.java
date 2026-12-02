package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class iof extends vnf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public iof(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        mof mofVar = new mof(Executors.callable(runnable, null));
        return new xnf(mofVar, this.b.schedule(mofVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hof hofVar = new hof(runnable);
        return new xnf(hofVar, this.b.scheduleAtFixedRate(hofVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hof hofVar = new hof(runnable);
        return new xnf(hofVar, this.b.scheduleWithFixedDelay(hofVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        mof mofVar = new mof(callable);
        return new xnf(mofVar, this.b.schedule(mofVar, j, timeUnit));
    }
}
