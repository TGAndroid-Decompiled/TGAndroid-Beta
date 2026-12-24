package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class m5g extends z4g implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public m5g(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        q5g q5gVar = new q5g(Executors.callable(runnable, null));
        return new b5g(q5gVar, this.b.schedule(q5gVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        l5g l5gVar = new l5g(runnable);
        return new b5g(l5gVar, this.b.scheduleAtFixedRate(l5gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        l5g l5gVar = new l5g(runnable);
        return new b5g(l5gVar, this.b.scheduleWithFixedDelay(l5gVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        q5g q5gVar = new q5g(callable);
        return new b5g(q5gVar, this.b.schedule(q5gVar, j, timeUnit));
    }
}
