package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class rgc extends dr4 implements RunnableFuture {
    public volatile qgc n;

    public rgc(Callable callable) {
        this.n = new qgc(this, callable);
    }

    @Override
    public final void d() {
        qgc qgcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (qgcVar = this.n) != null) {
            pw pwVar = qgc.e;
            pw pwVar2 = qgc.d;
            Runnable runnable = (Runnable) qgcVar.get();
            if (runnable instanceof Thread) {
                dy5 dy5Var = new dy5(qgcVar);
                dy5Var.a(Thread.currentThread());
                if (qgcVar.compareAndSet(runnable, dy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) qgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final String j() {
        qgc qgcVar = this.n;
        if (qgcVar != null) {
            return "task=[" + qgcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        qgc qgcVar = this.n;
        if (qgcVar != null) {
            qgcVar.run();
        }
        this.n = null;
    }
}
