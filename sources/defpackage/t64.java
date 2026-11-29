package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class t64 extends s64 implements ff3 {
    public final Executor c;

    public t64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(pvbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
                if (ax5Var != null) {
                    ax5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new kq3(scheduledFuture);
        }
        return ic3.w.a(j, pvbVar, sy2Var);
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            ttd ttdVar = new ttd(this, xb1Var, (byte) 8);
            sy2 sy2Var = xb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ttdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
                if (ax5Var != null) {
                    ax5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xb1Var.v(new sb1(scheduledFuture, (byte) 0));
        } else {
            ic3.w.b(j, xb1Var);
        }
    }

    @Override
    public final void c(sy2 sy2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
            if (ax5Var != null) {
                ax5Var.cancel(cancellationException);
            }
            yd3 yd3Var = iq3.a;
            yc3.c.c(sy2Var, runnable);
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
        if ((obj instanceof t64) && ((t64) obj).c == this.c) {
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
