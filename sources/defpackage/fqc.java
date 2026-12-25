package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class fqc extends yv4 implements RunnableFuture {
    public volatile eqc n;

    public fqc(Callable callable) {
        this.n = new eqc(this, callable);
    }

    @Override
    public final void d() {
        eqc eqcVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (eqcVar = this.n) != null) {
            rx rxVar = eqc.e;
            rx rxVar2 = eqc.d;
            Runnable runnable = (Runnable) eqcVar.get();
            if (runnable instanceof Thread) {
                m46 m46Var = new m46(eqcVar);
                m46Var.a(Thread.currentThread());
                if (eqcVar.compareAndSet(runnable, m46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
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
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            return "task=[" + eqcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            eqcVar.run();
        }
        this.n = null;
    }
}
