package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class fmf extends slf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public fmf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        jmf jmfVar = new jmf(Executors.callable(runnable, null));
        return new ulf(jmfVar, this.b.schedule(jmfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        emf emfVar = new emf(runnable);
        return new ulf(emfVar, this.b.scheduleAtFixedRate(emfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        emf emfVar = new emf(runnable);
        return new ulf(emfVar, this.b.scheduleWithFixedDelay(emfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        jmf jmfVar = new jmf(callable);
        return new ulf(jmfVar, this.b.schedule(jmfVar, j, timeUnit));
    }
}
