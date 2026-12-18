package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class mt7 extends jt7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public mt7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        jpc jpcVar = new jpc(Executors.callable(runnable, null));
        return new kt7(jpcVar, this.b.schedule(jpcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        lt7 lt7Var = new lt7(runnable);
        return new kt7(lt7Var, this.b.scheduleAtFixedRate(lt7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        lt7 lt7Var = new lt7(runnable);
        return new kt7(lt7Var, this.b.scheduleWithFixedDelay(lt7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        jpc jpcVar = new jpc(callable);
        return new kt7(jpcVar, this.b.schedule(jpcVar, j, timeUnit));
    }
}
