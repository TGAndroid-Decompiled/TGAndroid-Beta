package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class lof extends cnf implements RunnableFuture {
    public volatile fcc n;

    public lof(Callable callable) {
        this.n = new fcc(this, callable);
    }

    @Override
    public final String a() {
        fcc fccVar = this.n;
        if (fccVar != null) {
            return en4.x("task=[", fccVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        fcc fccVar;
        Object obj = this.a;
        if ((obj instanceof umf) && ((umf) obj).a && (fccVar = this.n) != null) {
            fw fwVar = fcc.h;
            fw fwVar2 = fcc.f;
            Runnable runnable = (Runnable) fccVar.get();
            if (runnable instanceof Thread) {
                qnf qnfVar = new qnf(fccVar);
                qnf.a(qnfVar, Thread.currentThread());
                if (fccVar.compareAndSet(runnable, qnfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) fccVar.getAndSet(fwVar2)) == fwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) fccVar.getAndSet(fwVar2)) == fwVar) {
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
        fcc fccVar = this.n;
        if (fccVar != null) {
            fccVar.run();
        }
        this.n = null;
    }
}
