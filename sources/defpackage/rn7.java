package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class rn7 extends on7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public rn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        l1f l1fVar = new l1f(Executors.callable(runnable, null));
        return new pn7(l1fVar, this.b.schedule(l1fVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        qn7 qn7Var = new qn7(runnable);
        return new pn7(qn7Var, this.b.scheduleAtFixedRate(qn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        qn7 qn7Var = new qn7(runnable);
        return new pn7(qn7Var, this.b.scheduleWithFixedDelay(qn7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        l1f l1fVar = new l1f(callable);
        return new pn7(l1fVar, this.b.schedule(l1fVar, j, timeUnit));
    }
}
