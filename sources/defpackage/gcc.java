package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class gcc extends zp4 implements RunnableFuture {
    public volatile fcc n;

    public gcc(Callable callable) {
        this.n = new fcc(this, callable);
    }

    @Override
    public final void d() {
        fcc fccVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (fccVar = this.n) != null) {
            fw fwVar = fcc.e;
            fw fwVar2 = fcc.d;
            Runnable runnable = (Runnable) fccVar.get();
            if (runnable instanceof Thread) {
                pv5 pv5Var = new pv5(fccVar);
                pv5Var.a(Thread.currentThread());
                if (fccVar.compareAndSet(runnable, pv5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) fccVar.getAndSet(fwVar2)) == fwVar) {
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
        fcc fccVar = this.n;
        if (fccVar != null) {
            return "task=[" + fccVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        fcc fccVar = this.n;
        if (fccVar != null) {
            fccVar.run();
        }
        this.n = null;
    }
}
