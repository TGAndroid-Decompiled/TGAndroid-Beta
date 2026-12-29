package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class uii extends hii implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public uii(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        yii yiiVar = new yii(Executors.callable(runnable, null));
        return new jii(yiiVar, this.b.schedule(yiiVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tii tiiVar = new tii(runnable);
        return new jii(tiiVar, this.b.scheduleAtFixedRate(tiiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tii tiiVar = new tii(runnable);
        return new jii(tiiVar, this.b.scheduleWithFixedDelay(tiiVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        yii yiiVar = new yii(callable);
        return new jii(yiiVar, this.b.schedule(yiiVar, j, timeUnit));
    }
}
