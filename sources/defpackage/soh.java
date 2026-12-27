package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class soh extends foh implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public soh(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        woh wohVar = new woh(Executors.callable(runnable, null));
        return new hoh(wohVar, this.b.schedule(wohVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        roh rohVar = new roh(runnable);
        return new hoh(rohVar, this.b.scheduleAtFixedRate(rohVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        roh rohVar = new roh(runnable);
        return new hoh(rohVar, this.b.scheduleWithFixedDelay(rohVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        woh wohVar = new woh(callable);
        return new hoh(wohVar, this.b.schedule(wohVar, j, timeUnit));
    }
}
