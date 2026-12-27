package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class kc4 extends jc4 implements bk3 {
    public final Executor c;

    public kc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(rwdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z76 z76Var = (z76) c23Var.get(ju7.b);
                if (z76Var != null) {
                    z76Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new tv3(scheduledFuture);
        }
        return mg3.w.a(j, rwdVar, c23Var);
    }

    @Override
    public final void b(long j, td1 td1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            sxf sxfVar = new sxf(this, td1Var, (byte) 8);
            c23 c23Var = td1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(sxfVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z76 z76Var = (z76) c23Var.get(ju7.b);
                if (z76Var != null) {
                    z76Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            td1Var.v(new od1(scheduledFuture, (byte) 0));
        } else {
            mg3.w.b(j, td1Var);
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
    public final void d(c23 c23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            z76 z76Var = (z76) c23Var.get(ju7.b);
            if (z76Var != null) {
                z76Var.cancel(cancellationException);
            }
            di3 di3Var = rv3.a;
            ch3.c.d(c23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof kc4) && ((kc4) obj).c == this.c) {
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
