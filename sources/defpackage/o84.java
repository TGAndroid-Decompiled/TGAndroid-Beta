package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class o84 extends n84 implements rg3 {
    public final Executor c;

    public o84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final es3 a(long j, z2c z2cVar, d03 d03Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(z2cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                u16 u16Var = (u16) d03Var.get(cm5.c);
                if (u16Var != null) {
                    u16Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new ds3(scheduledFuture);
        }
        return wd3.w.a(j, z2cVar, d03Var);
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            p1e p1eVar = new p1e(this, jc1Var, (byte) 8);
            d03 d03Var = jc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(p1eVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                u16 u16Var = (u16) d03Var.get(cm5.c);
                if (u16Var != null) {
                    u16Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            jc1Var.v(new ec1(scheduledFuture, (byte) 0));
        } else {
            wd3.w.b(j, jc1Var);
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            u16 u16Var = (u16) d03Var.get(cm5.c);
            if (u16Var != null) {
                u16Var.cancel(cancellationException);
            }
            mf3 mf3Var = bs3.a;
            me3.c.c(d03Var, runnable);
        }
    }

    @Override
    public final void close() {
        ExecutorService executorService;
        Executor executor = this.c;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof o84) && ((o84) obj).c == this.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override
    public final String toString() {
        return this.c.toString();
    }
}
