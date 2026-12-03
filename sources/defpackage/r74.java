package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class r74 extends q74 implements wf3 {
    public final Executor c;

    public r74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final gr3 a(long j, kyb kybVar, kz2 kz2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(kybVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
                if (cz5Var != null) {
                    cz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new fr3(scheduledFuture);
        }
        return ad3.w.a(j, kybVar, kz2Var);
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
            cxd cxdVar = new cxd(this, wb1Var, (byte) 8);
            kz2 kz2Var = wb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(cxdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
                if (cz5Var != null) {
                    cz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            wb1Var.v(new rb1(scheduledFuture, (byte) 0));
        } else {
            ad3.w.b(j, wb1Var);
        }
    }

    @Override
    public final void c(kz2 kz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
            if (cz5Var != null) {
                cz5Var.cancel(cancellationException);
            }
            qe3 qe3Var = dr3.a;
            qd3.c.c(kz2Var, runnable);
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
        if ((obj instanceof r74) && ((r74) obj).c == this.c) {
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
