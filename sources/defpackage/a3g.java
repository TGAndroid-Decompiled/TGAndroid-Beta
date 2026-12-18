package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class a3g extends n2g implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public a3g(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        e3g e3gVar = new e3g(Executors.callable(runnable, null));
        return new p2g(e3gVar, this.b.schedule(e3gVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        z2g z2gVar = new z2g(runnable);
        return new p2g(z2gVar, this.b.scheduleAtFixedRate(z2gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        z2g z2gVar = new z2g(runnable);
        return new p2g(z2gVar, this.b.scheduleWithFixedDelay(z2gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        e3g e3gVar = new e3g(callable);
        return new p2g(e3gVar, this.b.schedule(e3gVar, j, timeUnit));
    }
}
