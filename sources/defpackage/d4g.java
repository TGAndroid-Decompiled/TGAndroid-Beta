package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class d4g extends q3g implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public d4g(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        h4g h4gVar = new h4g(Executors.callable(runnable, null));
        return new s3g(h4gVar, this.b.schedule(h4gVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c4g c4gVar = new c4g(runnable);
        return new s3g(c4gVar, this.b.scheduleAtFixedRate(c4gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c4g c4gVar = new c4g(runnable);
        return new s3g(c4gVar, this.b.scheduleWithFixedDelay(c4gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        h4g h4gVar = new h4g(callable);
        return new s3g(h4gVar, this.b.schedule(h4gVar, j, timeUnit));
    }
}
