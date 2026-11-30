package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class a64 extends z54 implements he3 {
    public final Executor c;

    public a64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(kwbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
                if (ix5Var != null) {
                    ix5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new qp3(scheduledFuture);
        }
        return mb3.w.a(j, kwbVar, xx2Var);
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            avd avdVar = new avd(this, xa1Var, (byte) 8);
            xx2 xx2Var = xa1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(avdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
                if (ix5Var != null) {
                    ix5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xa1Var.v(new sa1(scheduledFuture, (byte) 0));
        } else {
            mb3.w.b(j, xa1Var);
        }
    }

    @Override
    public final void c(xx2 xx2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
            if (ix5Var != null) {
                ix5Var.cancel(cancellationException);
            }
            cd3 cd3Var = op3.a;
            cc3.c.c(xx2Var, runnable);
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
        if ((obj instanceof a64) && ((a64) obj).c == this.c) {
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
