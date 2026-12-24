package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class q5g extends h4g implements RunnableFuture {
    public volatile nrc n;

    public q5g(Callable callable) {
        this.n = new nrc(this, callable);
    }

    @Override
    public final String a() {
        nrc nrcVar = this.n;
        if (nrcVar != null) {
            return yz6.m("task=[", nrcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        nrc nrcVar;
        Object obj = this.a;
        if ((obj instanceof z3g) && ((z3g) obj).a && (nrcVar = this.n) != null) {
            rx rxVar = nrc.h;
            rx rxVar2 = nrc.f;
            Runnable runnable = (Runnable) nrcVar.get();
            if (runnable instanceof Thread) {
                v4g v4gVar = new v4g(nrcVar);
                v4g.a(v4gVar, Thread.currentThread());
                if (nrcVar.compareAndSet(runnable, v4gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) nrcVar.getAndSet(rxVar2)) == rxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) nrcVar.getAndSet(rxVar2)) == rxVar) {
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
        nrc nrcVar = this.n;
        if (nrcVar != null) {
            nrcVar.run();
        }
        this.n = null;
    }
}
