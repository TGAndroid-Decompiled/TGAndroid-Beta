package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class pec extends nq4 implements RunnableFuture {
    public volatile oec n;

    public pec(Callable callable) {
        this.n = new oec(this, callable);
    }

    @Override
    public final void d() {
        oec oecVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (oecVar = this.n) != null) {
            ow owVar = oec.e;
            ow owVar2 = oec.d;
            Runnable runnable = (Runnable) oecVar.get();
            if (runnable instanceof Thread) {
                ex5 ex5Var = new ex5(oecVar);
                ex5Var.a(Thread.currentThread());
                if (oecVar.compareAndSet(runnable, ex5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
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
        oec oecVar = this.n;
        if (oecVar != null) {
            return "task=[" + oecVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        oec oecVar = this.n;
        if (oecVar != null) {
            oecVar.run();
        }
        this.n = null;
    }
}
