package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class igc extends ar4 implements RunnableFuture {
    public volatile hgc n;

    public igc(Callable callable) {
        this.n = new hgc(this, callable);
    }

    @Override
    public final void d() {
        hgc hgcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (hgcVar = this.n) != null) {
            pw pwVar = hgc.e;
            pw pwVar2 = hgc.d;
            Runnable runnable = (Runnable) hgcVar.get();
            if (runnable instanceof Thread) {
                ay5 ay5Var = new ay5(hgcVar);
                ay5Var.a(Thread.currentThread());
                if (hgcVar.compareAndSet(runnable, ay5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) hgcVar.getAndSet(pwVar2)) == pwVar) {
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
        hgc hgcVar = this.n;
        if (hgcVar != null) {
            return "task=[" + hgcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        hgc hgcVar = this.n;
        if (hgcVar != null) {
            hgcVar.run();
        }
        this.n = null;
    }
}
