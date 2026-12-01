package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class pk7 extends mk7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public pk7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        kbc kbcVar = new kbc(Executors.callable(runnable, null));
        return new nk7(kbcVar, this.b.schedule(kbcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ok7 ok7Var = new ok7(runnable);
        return new nk7(ok7Var, this.b.scheduleAtFixedRate(ok7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ok7 ok7Var = new ok7(runnable);
        return new nk7(ok7Var, this.b.scheduleWithFixedDelay(ok7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        kbc kbcVar = new kbc(callable);
        return new nk7(kbcVar, this.b.schedule(kbcVar, j, timeUnit));
    }
}
