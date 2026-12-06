package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class gqf extends xof implements RunnableFuture {
    public volatile zdc n;

    public gqf(Callable callable) {
        this.n = new zdc(this, callable);
    }

    @Override
    public final String a() {
        zdc zdcVar = this.n;
        if (zdcVar != null) {
            return xg4.y("task=[", zdcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        zdc zdcVar;
        Object obj = this.a;
        if ((obj instanceof pof) && ((pof) obj).a && (zdcVar = this.n) != null) {
            kw kwVar = zdc.h;
            kw kwVar2 = zdc.f;
            Runnable runnable = (Runnable) zdcVar.get();
            if (runnable instanceof Thread) {
                lpf lpfVar = new lpf(zdcVar);
                lpf.a(lpfVar, Thread.currentThread());
                if (zdcVar.compareAndSet(runnable, lpfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) zdcVar.getAndSet(kwVar2)) == kwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) zdcVar.getAndSet(kwVar2)) == kwVar) {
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
        zdc zdcVar = this.n;
        if (zdcVar != null) {
            zdcVar.run();
        }
        this.n = null;
    }
}
