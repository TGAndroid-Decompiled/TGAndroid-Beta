package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class v64 extends u64 implements cf3 {
    public final Executor c;

    public v64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(sxbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
                if (gy5Var != null) {
                    gy5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new jq3(scheduledFuture);
        }
        return gc3.w.a(j, sxbVar, qy2Var);
    }

    @Override
    public final void b(long j, jb1 jb1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            ewd ewdVar = new ewd(this, jb1Var, (byte) 8);
            qy2 qy2Var = jb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ewdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
                if (gy5Var != null) {
                    gy5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            jb1Var.v(new eb1(scheduledFuture, (byte) 0));
        } else {
            gc3.w.b(j, jb1Var);
        }
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
            if (gy5Var != null) {
                gy5Var.cancel(cancellationException);
            }
            wd3 wd3Var = hq3.a;
            wc3.c.c(qy2Var, runnable);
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
        if ((obj instanceof v64) && ((v64) obj).c == this.c) {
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
