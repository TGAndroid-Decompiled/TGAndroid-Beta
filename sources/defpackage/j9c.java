package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class j9c extends io4 implements RunnableFuture {
    public volatile i9c n;

    public j9c(Callable callable) {
        this.n = new i9c(this, callable);
    }

    @Override
    public final void d() {
        i9c i9cVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (i9cVar = this.n) != null) {
            sw swVar = i9c.e;
            sw swVar2 = i9c.d;
            Runnable runnable = (Runnable) i9cVar.get();
            if (runnable instanceof Thread) {
                ot5 ot5Var = new ot5(i9cVar);
                ot5Var.a(Thread.currentThread());
                if (i9cVar.compareAndSet(runnable, ot5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) i9cVar.getAndSet(swVar2)) == swVar) {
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
        i9c i9cVar = this.n;
        if (i9cVar != null) {
            return "task=[" + i9cVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        i9c i9cVar = this.n;
        if (i9cVar != null) {
            i9cVar.run();
        }
        this.n = null;
    }
}
