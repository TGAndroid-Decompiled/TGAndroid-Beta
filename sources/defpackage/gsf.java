package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class gsf extends trf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public gsf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ksf ksfVar = new ksf(Executors.callable(runnable, null));
        return new vrf(ksfVar, this.b.schedule(ksfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fsf fsfVar = new fsf(runnable);
        return new vrf(fsfVar, this.b.scheduleAtFixedRate(fsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fsf fsfVar = new fsf(runnable);
        return new vrf(fsfVar, this.b.scheduleWithFixedDelay(fsfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ksf ksfVar = new ksf(callable);
        return new vrf(ksfVar, this.b.schedule(ksfVar, j, timeUnit));
    }
}
