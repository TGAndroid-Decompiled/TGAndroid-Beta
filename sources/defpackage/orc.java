package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class orc extends aw4 implements RunnableFuture {
    public volatile nrc n;

    public orc(Callable callable) {
        this.n = new nrc(this, callable);
    }

    @Override
    public final void d() {
        nrc nrcVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (nrcVar = this.n) != null) {
            rx rxVar = nrc.e;
            rx rxVar2 = nrc.d;
            Runnable runnable = (Runnable) nrcVar.get();
            if (runnable instanceof Thread) {
                p46 p46Var = new p46(nrcVar);
                p46Var.a(Thread.currentThread());
                if (nrcVar.compareAndSet(runnable, p46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) nrcVar.getAndSet(rxVar2)) == rxVar) {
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
        nrc nrcVar = this.n;
        if (nrcVar != null) {
            return "task=[" + nrcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        nrc nrcVar = this.n;
        if (nrcVar != null) {
            nrcVar.run();
        }
        this.n = null;
    }
}
