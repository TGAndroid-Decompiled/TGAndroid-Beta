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
    public final fr3 a(long j, lyb lybVar, jz2 jz2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(lybVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
                if (bz5Var != null) {
                    bz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new er3(scheduledFuture);
        }
        return zc3.w.a(j, lybVar, jz2Var);
    }

    @Override
    public final void b(long j, vb1 vb1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            dxd dxdVar = new dxd(this, vb1Var, (byte) 8);
            jz2 jz2Var = vb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(dxdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
                if (bz5Var != null) {
                    bz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            vb1Var.v(new qb1(scheduledFuture, (byte) 0));
        } else {
            zc3.w.b(j, vb1Var);
        }
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
            if (bz5Var != null) {
                bz5Var.cancel(cancellationException);
            }
            pe3 pe3Var = cr3.a;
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
