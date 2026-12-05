package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class q74 extends p74 implements vf3 {
    public final Executor c;

    public q74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(a0cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
                if (mz5Var != null) {
                    mz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new fr3(scheduledFuture);
        }
        return zc3.w.a(j, a0cVar, jz2Var);
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            syd sydVar = new syd(this, wb1Var, (byte) 8);
            jz2 jz2Var = wb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(sydVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
                if (mz5Var != null) {
                    mz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            wb1Var.v(new rb1(scheduledFuture, (byte) 0));
        } else {
            zc3.w.b(j, wb1Var);
        }
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
            if (mz5Var != null) {
                mz5Var.cancel(cancellationException);
            }
            pe3 pe3Var = dr3.a;
            pd3.c.c(jz2Var, runnable);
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
        if ((obj instanceof q74) && ((q74) obj).c == this.c) {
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
