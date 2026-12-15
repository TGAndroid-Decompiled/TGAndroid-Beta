package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class pn7 extends mn7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public pn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        igc igcVar = new igc(Executors.callable(runnable, null));
        return new nn7(igcVar, this.b.schedule(igcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        on7 on7Var = new on7(runnable);
        return new nn7(on7Var, this.b.scheduleAtFixedRate(on7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        on7 on7Var = new on7(runnable);
        return new nn7(on7Var, this.b.scheduleWithFixedDelay(on7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        igc igcVar = new igc(callable);
        return new nn7(igcVar, this.b.schedule(igcVar, j, timeUnit));
    }
}
