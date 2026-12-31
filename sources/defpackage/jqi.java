package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class jqi extends api implements RunnableFuture {
    public volatile idf n;

    public jqi(Callable callable) {
        this.n = new idf(this, callable);
    }

    @Override
    public final String a() {
        idf idfVar = this.n;
        if (idfVar != null) {
            return zo6.o("task=[", idfVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        idf idfVar;
        Object obj = this.a;
        if ((obj instanceof soi) && ((soi) obj).a && (idfVar = this.n) != null) {
            yw ywVar = idf.h;
            yw ywVar2 = idf.f;
            Runnable runnable = (Runnable) idfVar.get();
            if (runnable instanceof Thread) {
                opi opiVar = new opi(idfVar);
                opi.a(opiVar, Thread.currentThread());
                if (idfVar.compareAndSet(runnable, opiVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) idfVar.getAndSet(ywVar2)) == ywVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) idfVar.getAndSet(ywVar2)) == ywVar) {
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
        idf idfVar = this.n;
        if (idfVar != null) {
            idfVar.run();
        }
        this.n = null;
    }
}
