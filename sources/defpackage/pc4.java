package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class pc4 extends oc4 implements ik3 {
    public final Executor c;

    public pc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(dccVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                e86 e86Var = (e86) i23Var.get(zt7.b);
                if (e86Var != null) {
                    e86Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new xv3(scheduledFuture);
        }
        return sg3.w.a(j, dccVar, i23Var);
    }

    @Override
    public final void b(long j, xd1 xd1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            dde ddeVar = new dde(this, xd1Var, (byte) 8);
            i23 i23Var = xd1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ddeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                e86 e86Var = (e86) i23Var.get(zt7.b);
                if (e86Var != null) {
                    e86Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xd1Var.v(new sd1(scheduledFuture, (byte) 0));
        } else {
            sg3.w.b(j, xd1Var);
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
    public final void d(i23 i23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            e86 e86Var = (e86) i23Var.get(zt7.b);
            if (e86Var != null) {
                e86Var.cancel(cancellationException);
            }
            ki3 ki3Var = vv3.a;
            ih3.c.d(i23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof pc4) && ((pc4) obj).c == this.c) {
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
