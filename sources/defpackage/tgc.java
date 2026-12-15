package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class tgc extends dr4 implements RunnableFuture {
    public volatile sgc n;

    public tgc(Callable callable) {
        this.n = new sgc(this, callable);
    }

    @Override
    public final void d() {
        sgc sgcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (sgcVar = this.n) != null) {
            pw pwVar = sgc.e;
            pw pwVar2 = sgc.d;
            Runnable runnable = (Runnable) sgcVar.get();
            if (runnable instanceof Thread) {
                fy5 fy5Var = new fy5(sgcVar);
                fy5Var.a(Thread.currentThread());
                if (sgcVar.compareAndSet(runnable, fy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) sgcVar.getAndSet(pwVar2)) == pwVar) {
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
        sgc sgcVar = this.n;
        if (sgcVar != null) {
            return "task=[" + sgcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        sgc sgcVar = this.n;
        if (sgcVar != null) {
            sgcVar.run();
        }
        this.n = null;
    }
}
