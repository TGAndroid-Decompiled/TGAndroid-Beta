package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class jdf extends lp4 implements RunnableFuture {
    public volatile idf n;

    public jdf(Callable callable) {
        this.n = new idf(this, callable);
    }

    @Override
    public final void f() {
        idf idfVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (idfVar = this.n) != null) {
            yw ywVar = idf.e;
            yw ywVar2 = idf.d;
            Runnable runnable = (Runnable) idfVar.get();
            if (runnable instanceof Thread) {
                kv5 kv5Var = new kv5(idfVar);
                kv5Var.a(Thread.currentThread());
                if (idfVar.compareAndSet(runnable, kv5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) idfVar.getAndSet(ywVar2)) == ywVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final String l() {
        idf idfVar = this.n;
        if (idfVar != null) {
            return "task=[" + idfVar + "]";
        }
        return super.l();
    }

    @Override
    public final void run() {
        idf idfVar = this.n;
        if (idfVar != null) {
            idfVar.run();
        }
        this.n = null;
    }
}
