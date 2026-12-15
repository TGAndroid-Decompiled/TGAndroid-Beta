package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class ksf extends brf implements RunnableFuture {
    public volatile hgc n;

    public ksf(Callable callable) {
        this.n = new hgc(this, callable);
    }

    @Override
    public final String a() {
        hgc hgcVar = this.n;
        if (hgcVar != null) {
            return go4.x("task=[", hgcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        hgc hgcVar;
        Object obj = this.a;
        if ((obj instanceof tqf) && ((tqf) obj).a && (hgcVar = this.n) != null) {
            pw pwVar = hgc.h;
            pw pwVar2 = hgc.f;
            Runnable runnable = (Runnable) hgcVar.get();
            if (runnable instanceof Thread) {
                prf prfVar = new prf(hgcVar);
                prf.a(prfVar, Thread.currentThread());
                if (hgcVar.compareAndSet(runnable, prfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) hgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) hgcVar.getAndSet(pwVar2)) == pwVar) {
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
        hgc hgcVar = this.n;
        if (hgcVar != null) {
            hgcVar.run();
        }
        this.n = null;
    }
}
