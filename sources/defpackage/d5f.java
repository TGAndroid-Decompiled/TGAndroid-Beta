package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class d5f extends xr4 implements RunnableFuture {
    public volatile c5f n;

    public d5f(Callable callable) {
        this.n = new c5f(this, callable);
    }

    @Override
    public final void d() {
        c5f c5fVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (c5fVar = this.n) != null) {
            bx bxVar = c5f.e;
            bx bxVar2 = c5f.d;
            Runnable runnable = (Runnable) c5fVar.get();
            if (runnable instanceof Thread) {
                uy5 uy5Var = new uy5(c5fVar);
                uy5Var.a(Thread.currentThread());
                if (c5fVar.compareAndSet(runnable, uy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) c5fVar.getAndSet(bxVar2)) == bxVar) {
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
        c5f c5fVar = this.n;
        if (c5fVar != null) {
            return "task=[" + c5fVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        c5f c5fVar = this.n;
        if (c5fVar != null) {
            c5fVar.run();
        }
        this.n = null;
    }
}
