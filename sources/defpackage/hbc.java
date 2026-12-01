package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class hbc extends ep4 implements RunnableFuture {
    public volatile gbc n;

    public hbc(Callable callable) {
        this.n = new gbc(this, callable);
    }

    @Override
    public final void d() {
        gbc gbcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (gbcVar = this.n) != null) {
            rv rvVar = gbc.e;
            rv rvVar2 = gbc.d;
            Runnable runnable = (Runnable) gbcVar.get();
            if (runnable instanceof Thread) {
                tu5 tu5Var = new tu5(gbcVar);
                tu5Var.a(Thread.currentThread());
                if (gbcVar.compareAndSet(runnable, tu5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) gbcVar.getAndSet(rvVar2)) == rvVar) {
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
        gbc gbcVar = this.n;
        if (gbcVar != null) {
            return "task=[" + gbcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        gbc gbcVar = this.n;
        if (gbcVar != null) {
            gbcVar.run();
        }
        this.n = null;
    }
}
