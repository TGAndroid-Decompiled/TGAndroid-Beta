package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class fn7 extends cn7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public fn7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        uec uecVar = new uec(Executors.callable(runnable, null));
        return new dn7(uecVar, this.b.schedule(uecVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        en7 en7Var = new en7(runnable);
        return new dn7(en7Var, this.b.scheduleAtFixedRate(en7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        en7 en7Var = new en7(runnable);
        return new dn7(en7Var, this.b.scheduleWithFixedDelay(en7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        uec uecVar = new uec(callable);
        return new dn7(uecVar, this.b.schedule(uecVar, j, timeUnit));
    }
}
