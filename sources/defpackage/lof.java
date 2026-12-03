package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class lof extends cnf implements RunnableFuture {
    public volatile ecc n;

    public lof(Callable callable) {
        this.n = new ecc(this, callable);
    }

    @Override
    public final String a() {
        ecc eccVar = this.n;
        if (eccVar != null) {
            return ig4.y("task=[", eccVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        ecc eccVar;
        Object obj = this.a;
        if ((obj instanceof umf) && ((umf) obj).a && (eccVar = this.n) != null) {
            ew ewVar = ecc.h;
            ew ewVar2 = ecc.f;
            Runnable runnable = (Runnable) eccVar.get();
            if (runnable instanceof Thread) {
                qnf qnfVar = new qnf(eccVar);
                qnf.a(qnfVar, Thread.currentThread());
                if (eccVar.compareAndSet(runnable, qnfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eccVar.getAndSet(ewVar2)) == ewVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eccVar.getAndSet(ewVar2)) == ewVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final void run() {
        ecc eccVar = this.n;
        if (eccVar != null) {
            eccVar.run();
        }
        this.n = null;
    }
}
