package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class l1f extends wr4 implements RunnableFuture {
    public volatile k1f n;

    public l1f(Callable callable) {
        this.n = new k1f(this, callable);
    }

    @Override
    public final void d() {
        k1f k1fVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (k1fVar = this.n) != null) {
            bx bxVar = k1f.e;
            bx bxVar2 = k1f.d;
            Runnable runnable = (Runnable) k1fVar.get();
            if (runnable instanceof Thread) {
                ty5 ty5Var = new ty5(k1fVar);
                ty5Var.a(Thread.currentThread());
                if (k1fVar.compareAndSet(runnable, ty5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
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
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            return "task=[" + k1fVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            k1fVar.run();
        }
        this.n = null;
    }
}
