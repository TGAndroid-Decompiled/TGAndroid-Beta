package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class fcc extends xp4 implements RunnableFuture {
    public volatile ecc n;

    public fcc(Callable callable) {
        this.n = new ecc(this, callable);
    }

    @Override
    public final void d() {
        ecc eccVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (eccVar = this.n) != null) {
            ew ewVar = ecc.e;
            ew ewVar2 = ecc.d;
            Runnable runnable = (Runnable) eccVar.get();
            if (runnable instanceof Thread) {
                nv5 nv5Var = new nv5(eccVar);
                nv5Var.a(Thread.currentThread());
                if (eccVar.compareAndSet(runnable, nv5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) eccVar.getAndSet(ewVar2)) == ewVar) {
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
        ecc eccVar = this.n;
        if (eccVar != null) {
            return "task=[" + eccVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        ecc eccVar = this.n;
        if (eccVar != null) {
            eccVar.run();
        }
        this.n = null;
    }
}
