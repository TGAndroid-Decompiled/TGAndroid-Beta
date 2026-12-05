package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class aqf extends rof implements RunnableFuture {
    public volatile udc n;

    public aqf(Callable callable) {
        this.n = new udc(this, callable);
    }

    @Override
    public final String a() {
        udc udcVar = this.n;
        if (udcVar != null) {
            return wx6.o("task=[", udcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        udc udcVar;
        Object obj = this.a;
        if ((obj instanceof jof) && ((jof) obj).a && (udcVar = this.n) != null) {
            fw fwVar = udc.h;
            fw fwVar2 = udc.f;
            Runnable runnable = (Runnable) udcVar.get();
            if (runnable instanceof Thread) {
                fpf fpfVar = new fpf(udcVar);
                fpf.a(fpfVar, Thread.currentThread());
                if (udcVar.compareAndSet(runnable, fpfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) udcVar.getAndSet(fwVar2)) == fwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) udcVar.getAndSet(fwVar2)) == fwVar) {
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
        udc udcVar = this.n;
        if (udcVar != null) {
            udcVar.run();
        }
        this.n = null;
    }
}
