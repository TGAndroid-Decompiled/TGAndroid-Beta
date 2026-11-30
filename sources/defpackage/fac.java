package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class fac extends io4 implements RunnableFuture {
    public volatile eac n;

    public fac(Callable callable) {
        this.n = new eac(this, callable);
    }

    @Override
    public final void d() {
        eac eacVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (eacVar = this.n) != null) {
            sv svVar = eac.e;
            sv svVar2 = eac.d;
            Runnable runnable = (Runnable) eacVar.get();
            if (runnable instanceof Thread) {
                wt5 wt5Var = new wt5(eacVar);
                wt5Var.a(Thread.currentThread());
                if (eacVar.compareAndSet(runnable, wt5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) eacVar.getAndSet(svVar2)) == svVar) {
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
        eac eacVar = this.n;
        if (eacVar != null) {
            return "task=[" + eacVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        eac eacVar = this.n;
        if (eacVar != null) {
            eacVar.run();
        }
        this.n = null;
    }
}
