package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class h4g extends y2g implements RunnableFuture {
    public volatile eqc n;

    public h4g(Callable callable) {
        this.n = new eqc(this, callable);
    }

    @Override
    public final String a() {
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            return jz6.n("task=[", eqcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        eqc eqcVar;
        Object obj = this.a;
        if ((obj instanceof q2g) && ((q2g) obj).a && (eqcVar = this.n) != null) {
            rx rxVar = eqc.h;
            rx rxVar2 = eqc.f;
            Runnable runnable = (Runnable) eqcVar.get();
            if (runnable instanceof Thread) {
                m3g m3gVar = new m3g(eqcVar);
                m3g.a(m3gVar, Thread.currentThread());
                if (eqcVar.compareAndSet(runnable, m3gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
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
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            eqcVar.run();
        }
        this.n = null;
    }
}
