package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class li7 extends ii7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public li7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        y8c y8cVar = new y8c(Executors.callable(runnable, null));
        return new ji7(y8cVar, this.b.schedule(y8cVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ki7 ki7Var = new ki7(runnable);
        return new ji7(ki7Var, this.b.scheduleAtFixedRate(ki7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ki7 ki7Var = new ki7(runnable);
        return new ji7(ki7Var, this.b.scheduleWithFixedDelay(ki7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        y8c y8cVar = new y8c(callable);
        return new ji7(y8cVar, this.b.schedule(y8cVar, j, timeUnit));
    }
}
