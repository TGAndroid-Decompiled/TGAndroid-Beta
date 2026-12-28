package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class efi extends vdi implements RunnableFuture {
    public volatile k1f n;

    public efi(Callable callable) {
        this.n = new k1f(this, callable);
    }

    @Override
    public final String a() {
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            return ss6.o("task=[", k1fVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        k1f k1fVar;
        Object obj = this.a;
        if ((obj instanceof ndi) && ((ndi) obj).a && (k1fVar = this.n) != null) {
            bx bxVar = k1f.h;
            bx bxVar2 = k1f.f;
            Runnable runnable = (Runnable) k1fVar.get();
            if (runnable instanceof Thread) {
                jei jeiVar = new jei(k1fVar);
                jei.a(jeiVar, Thread.currentThread());
                if (k1fVar.compareAndSet(runnable, jeiVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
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
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            k1fVar.run();
        }
        this.n = null;
    }
}
