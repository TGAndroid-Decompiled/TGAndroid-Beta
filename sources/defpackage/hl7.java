package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class hl7 extends el7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public hl7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        fcc fccVar = new fcc(Executors.callable(runnable, null));
        return new fl7(fccVar, this.b.schedule(fccVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gl7 gl7Var = new gl7(runnable);
        return new fl7(gl7Var, this.b.scheduleAtFixedRate(gl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gl7 gl7Var = new gl7(runnable);
        return new fl7(gl7Var, this.b.scheduleWithFixedDelay(gl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        fcc fccVar = new fcc(callable);
        return new fl7(fccVar, this.b.schedule(fccVar, j, timeUnit));
    }
}
