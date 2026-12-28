package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class afi extends nei implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public afi(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        efi efiVar = new efi(Executors.callable(runnable, null));
        return new pei(efiVar, this.b.schedule(efiVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zei zeiVar = new zei(runnable);
        return new pei(zeiVar, this.b.scheduleAtFixedRate(zeiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zei zeiVar = new zei(runnable);
        return new pei(zeiVar, this.b.scheduleWithFixedDelay(zeiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        efi efiVar = new efi(callable);
        return new pei(efiVar, this.b.schedule(efiVar, j, timeUnit));
    }
}
