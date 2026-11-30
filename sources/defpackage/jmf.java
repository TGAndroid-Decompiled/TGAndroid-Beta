package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class jmf extends alf implements RunnableFuture {
    public volatile eac n;

    public jmf(Callable callable) {
        this.n = new eac(this, callable);
    }

    @Override
    public final String a() {
        eac eacVar = this.n;
        if (eacVar != null) {
            return uv6.o("task=[", eacVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        eac eacVar;
        Object obj = this.a;
        if ((obj instanceof skf) && ((skf) obj).a && (eacVar = this.n) != null) {
            sv svVar = eac.h;
            sv svVar2 = eac.f;
            Runnable runnable = (Runnable) eacVar.get();
            if (runnable instanceof Thread) {
                olf olfVar = new olf(eacVar);
                olf.a(olfVar, Thread.currentThread());
                if (eacVar.compareAndSet(runnable, olfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eacVar.getAndSet(svVar2)) == svVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eacVar.getAndSet(svVar2)) == svVar) {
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
        eac eacVar = this.n;
        if (eacVar != null) {
            eacVar.run();
        }
        this.n = null;
    }
}
