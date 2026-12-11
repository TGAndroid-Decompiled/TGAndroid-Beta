package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class rqf extends ipf implements RunnableFuture {
    public volatile oec n;

    public rqf(Callable callable) {
        this.n = new oec(this, callable);
    }

    @Override
    public final String a() {
        oec oecVar = this.n;
        if (oecVar != null) {
            return ah4.y("task=[", oecVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        oec oecVar;
        Object obj = this.a;
        if ((obj instanceof apf) && ((apf) obj).a && (oecVar = this.n) != null) {
            ow owVar = oec.h;
            ow owVar2 = oec.f;
            Runnable runnable = (Runnable) oecVar.get();
            if (runnable instanceof Thread) {
                wpf wpfVar = new wpf(oecVar);
                wpf.a(wpfVar, Thread.currentThread());
                if (oecVar.compareAndSet(runnable, wpfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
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
        oec oecVar = this.n;
        if (oecVar != null) {
            oecVar.run();
        }
        this.n = null;
    }
}
