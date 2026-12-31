package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class fqi extends spi implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public fqi(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        b3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        jqi jqiVar = new jqi(Executors.callable(runnable, null));
        return new upi(jqiVar, this.b.schedule(jqiVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        eqi eqiVar = new eqi(runnable);
        return new upi(eqiVar, this.b.scheduleAtFixedRate(eqiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        eqi eqiVar = new eqi(runnable);
        return new upi(eqiVar, this.b.scheduleWithFixedDelay(eqiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        jqi jqiVar = new jqi(callable);
        return new upi(jqiVar, this.b.schedule(jqiVar, j, timeUnit));
    }
}
