package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class uec extends pq4 implements RunnableFuture {
    public volatile tec n;

    public uec(Callable callable) {
        this.n = new tec(this, callable);
    }

    @Override
    public final void d() {
        tec tecVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (tecVar = this.n) != null) {
            pw pwVar = tec.e;
            pw pwVar2 = tec.d;
            Runnable runnable = (Runnable) tecVar.get();
            if (runnable instanceof Thread) {
                gx5 gx5Var = new gx5(tecVar);
                gx5Var.a(Thread.currentThread());
                if (tecVar.compareAndSet(runnable, gx5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) tecVar.getAndSet(pwVar2)) == pwVar) {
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
        tec tecVar = this.n;
        if (tecVar != null) {
            return "task=[" + tecVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        tec tecVar = this.n;
        if (tecVar != null) {
            tecVar.run();
        }
        this.n = null;
    }
}
