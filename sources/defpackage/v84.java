package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class v84 extends u84 implements gh3 {
    public final Executor c;

    public v84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(tneVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h26 h26Var = (h26) hz2Var.get(gn7.b);
                if (h26Var != null) {
                    h26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new ss3(scheduledFuture);
        }
        return pd3.w.a(j, tneVar, hz2Var);
    }

    @Override
    public final void b(long j, lc1 lc1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            zng zngVar = new zng(this, lc1Var, (byte) 8);
            hz2 hz2Var = lc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(zngVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h26 h26Var = (h26) hz2Var.get(gn7.b);
                if (h26Var != null) {
                    h26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            lc1Var.v(new gc1(scheduledFuture, (byte) 0));
        } else {
            pd3.w.b(j, lc1Var);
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
    public final void d(hz2 hz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            h26 h26Var = (h26) hz2Var.get(gn7.b);
            if (h26Var != null) {
                h26Var.cancel(cancellationException);
            }
            jf3 jf3Var = qs3.a;
            he3.c.d(hz2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof v84) && ((v84) obj).c == this.c) {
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
