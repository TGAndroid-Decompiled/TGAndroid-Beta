package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class sae extends uv4 implements RunnableFuture {
    public volatile rae n;

    public sae(Callable callable) {
        this.n = new rae(this, callable);
    }

    @Override
    public final void d() {
        rae raeVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (raeVar = this.n) != null) {
            px pxVar = rae.e;
            px pxVar2 = rae.d;
            Runnable runnable = (Runnable) raeVar.get();
            if (runnable instanceof Thread) {
                h46 h46Var = new h46(raeVar);
                h46Var.a(Thread.currentThread());
                if (raeVar.compareAndSet(runnable, h46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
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
        rae raeVar = this.n;
        if (raeVar != null) {
            return "task=[" + raeVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        rae raeVar = this.n;
        if (raeVar != null) {
            raeVar.run();
        }
        this.n = null;
    }
}
