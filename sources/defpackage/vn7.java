package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class vn7 extends sn7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public vn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        tgc tgcVar = new tgc(Executors.callable(runnable, null));
        return new tn7(tgcVar, this.b.schedule(tgcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        un7 un7Var = new un7(runnable);
        return new tn7(un7Var, this.b.scheduleAtFixedRate(un7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        un7 un7Var = new un7(runnable);
        return new tn7(un7Var, this.b.scheduleWithFixedDelay(un7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        tgc tgcVar = new tgc(callable);
        return new tn7(tgcVar, this.b.schedule(tgcVar, j, timeUnit));
    }
}
