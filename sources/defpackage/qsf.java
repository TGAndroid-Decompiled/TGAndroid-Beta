package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class qsf extends dsf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public qsf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        usf usfVar = new usf(Executors.callable(runnable, null));
        return new fsf(usfVar, this.b.schedule(usfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        psf psfVar = new psf(runnable);
        return new fsf(psfVar, this.b.scheduleAtFixedRate(psfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        psf psfVar = new psf(runnable);
        return new fsf(psfVar, this.b.scheduleWithFixedDelay(psfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        usf usfVar = new usf(callable);
        return new fsf(usfVar, this.b.schedule(usfVar, j, timeUnit));
    }
}
