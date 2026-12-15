package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class n84 extends m84 implements rg3 {
    public final Executor c;

    public n84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final ds3 a(long j, v2c v2cVar, d03 d03Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(v2cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                r16 r16Var = (r16) d03Var.get(zl5.c);
                if (r16Var != null) {
                    r16Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new cs3(scheduledFuture);
        }
        return wd3.w.a(j, v2cVar, d03Var);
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
            l1e l1eVar = new l1e(this, jc1Var, (byte) 8);
            d03 d03Var = jc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(l1eVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                r16 r16Var = (r16) d03Var.get(zl5.c);
                if (r16Var != null) {
                    r16Var.cancel(cancellationException);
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
            r16 r16Var = (r16) d03Var.get(zl5.c);
            if (r16Var != null) {
                r16Var.cancel(cancellationException);
            }
            mf3 mf3Var = as3.a;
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
        if ((obj instanceof n84) && ((n84) obj).c == this.c) {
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
