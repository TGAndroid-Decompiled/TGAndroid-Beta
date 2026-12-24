package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class gwf extends xuf implements RunnableFuture {
    public volatile hjc n;

    public gwf(Callable callable) {
        this.n = new hjc(this, callable);
    }

    @Override
    public final String a() {
        hjc hjcVar = this.n;
        if (hjcVar != null) {
            return ho4.x("task=[", hjcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        hjc hjcVar;
        Object obj = this.a;
        if ((obj instanceof puf) && ((puf) obj).a && (hjcVar = this.n) != null) {
            pw pwVar = hjc.h;
            pw pwVar2 = hjc.f;
            Runnable runnable = (Runnable) hjcVar.get();
            if (runnable instanceof Thread) {
                lvf lvfVar = new lvf(hjcVar);
                lvf.a(lvfVar, Thread.currentThread());
                if (hjcVar.compareAndSet(runnable, lvfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) hjcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) hjcVar.getAndSet(pwVar2)) == pwVar) {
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
        hjc hjcVar = this.n;
        if (hjcVar != null) {
            hjcVar.run();
        }
        this.n = null;
    }
}
