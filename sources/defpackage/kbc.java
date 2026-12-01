package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class kbc extends fp4 implements RunnableFuture {
    public volatile jbc n;

    public kbc(Callable callable) {
        this.n = new jbc(this, callable);
    }

    @Override
    public final void d() {
        jbc jbcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (jbcVar = this.n) != null) {
            rv rvVar = jbc.e;
            rv rvVar2 = jbc.d;
            Runnable runnable = (Runnable) jbcVar.get();
            if (runnable instanceof Thread) {
                uu5 uu5Var = new uu5(jbcVar);
                uu5Var.a(Thread.currentThread());
                if (jbcVar.compareAndSet(runnable, uu5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) jbcVar.getAndSet(rvVar2)) == rvVar) {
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
        jbc jbcVar = this.n;
        if (jbcVar != null) {
            return "task=[" + jbcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        jbc jbcVar = this.n;
        if (jbcVar != null) {
            jbcVar.run();
        }
        this.n = null;
    }
}
