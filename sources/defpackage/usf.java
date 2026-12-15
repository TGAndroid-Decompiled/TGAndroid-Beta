package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class usf extends hsf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public usf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ysf ysfVar = new ysf(Executors.callable(runnable, null));
        return new jsf(ysfVar, this.b.schedule(ysfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tsf tsfVar = new tsf(runnable);
        return new jsf(tsfVar, this.b.scheduleAtFixedRate(tsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tsf tsfVar = new tsf(runnable);
        return new jsf(tsfVar, this.b.scheduleWithFixedDelay(tsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ysf ysfVar = new ysf(callable);
        return new jsf(ysfVar, this.b.schedule(ysfVar, j, timeUnit));
    }
}
