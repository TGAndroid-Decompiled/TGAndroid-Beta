package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class rkf extends ijf implements RunnableFuture {
    public volatile x8c n;

    public rkf(Callable callable) {
        this.n = new x8c(this, callable);
    }

    @Override
    public final String a() {
        x8c x8cVar = this.n;
        if (x8cVar != null) {
            return me4.y("task=[", x8cVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        x8c x8cVar;
        Object obj = this.a;
        if ((obj instanceof ajf) && ((ajf) obj).a && (x8cVar = this.n) != null) {
            sv svVar = x8c.h;
            sv svVar2 = x8c.f;
            Runnable runnable = (Runnable) x8cVar.get();
            if (runnable instanceof Thread) {
                wjf wjfVar = new wjf(x8cVar);
                wjf.a(wjfVar, Thread.currentThread());
                if (x8cVar.compareAndSet(runnable, wjfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) x8cVar.getAndSet(svVar2)) == svVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) x8cVar.getAndSet(svVar2)) == svVar) {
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
        x8c x8cVar = this.n;
        if (x8cVar != null) {
            x8cVar.run();
        }
        this.n = null;
    }
}
