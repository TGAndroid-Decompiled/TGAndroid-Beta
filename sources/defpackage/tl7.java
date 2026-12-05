package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class tl7 extends ql7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public tl7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        vdc vdcVar = new vdc(Executors.callable(runnable, null));
        return new rl7(vdcVar, this.b.schedule(vdcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sl7 sl7Var = new sl7(runnable);
        return new rl7(sl7Var, this.b.scheduleAtFixedRate(sl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sl7 sl7Var = new sl7(runnable);
        return new rl7(sl7Var, this.b.scheduleWithFixedDelay(sl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        vdc vdcVar = new vdc(callable);
        return new rl7(vdcVar, this.b.schedule(vdcVar, j, timeUnit));
    }
}
