package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class usf extends lrf implements RunnableFuture {
    public volatile ogc n;

    public usf(Callable callable) {
        this.n = new ogc(this, callable);
    }

    @Override
    public final String a() {
        ogc ogcVar = this.n;
        if (ogcVar != null) {
            return io4.x("task=[", ogcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        ogc ogcVar;
        Object obj = this.a;
        if ((obj instanceof drf) && ((drf) obj).a && (ogcVar = this.n) != null) {
            pw pwVar = ogc.h;
            pw pwVar2 = ogc.f;
            Runnable runnable = (Runnable) ogcVar.get();
            if (runnable instanceof Thread) {
                zrf zrfVar = new zrf(ogcVar);
                zrf.a(zrfVar, Thread.currentThread());
                if (ogcVar.compareAndSet(runnable, zrfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) ogcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) ogcVar.getAndSet(pwVar2)) == pwVar) {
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
        ogc ogcVar = this.n;
        if (ogcVar != null) {
            ogcVar.run();
        }
        this.n = null;
    }
}
