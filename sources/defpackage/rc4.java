package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class rc4 extends qc4 implements kk3 {
    public final Executor c;

    public rc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(ndcVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h86 h86Var = (h86) k23Var.get(nu7.b);
                if (h86Var != null) {
                    h86Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new zv3(scheduledFuture);
        }
        return ug3.w.a(j, ndcVar, k23Var);
    }

    @Override
    public final void b(long j, zd1 zd1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            mee meeVar = new mee(this, zd1Var, (byte) 8);
            k23 k23Var = zd1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(meeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h86 h86Var = (h86) k23Var.get(nu7.b);
                if (h86Var != null) {
                    h86Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            zd1Var.v(new ud1(scheduledFuture, (byte) 0));
        } else {
            ug3.w.b(j, zd1Var);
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

    @Override
    public final void d(k23 k23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            h86 h86Var = (h86) k23Var.get(nu7.b);
            if (h86Var != null) {
                h86Var.cancel(cancellationException);
            }
            mi3 mi3Var = xv3.a;
            kh3.c.d(k23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof rc4) && ((rc4) obj).c == this.c) {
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
