package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class il7 extends fl7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public il7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        gcc gccVar = new gcc(Executors.callable(runnable, null));
        return new gl7(gccVar, this.b.schedule(gccVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hl7 hl7Var = new hl7(runnable);
        return new gl7(hl7Var, this.b.scheduleAtFixedRate(hl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        hl7 hl7Var = new hl7(runnable);
        return new gl7(hl7Var, this.b.scheduleWithFixedDelay(hl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        gcc gccVar = new gcc(callable);
        return new gl7(gccVar, this.b.schedule(gccVar, j, timeUnit));
    }
}
