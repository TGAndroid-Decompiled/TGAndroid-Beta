package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class inf extends zlf implements RunnableFuture {
    public volatile gbc n;

    public inf(Callable callable) {
        this.n = new gbc(this, callable);
    }

    @Override
    public final String a() {
        gbc gbcVar = this.n;
        if (gbcVar != null) {
            return rw6.o("task=[", gbcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        gbc gbcVar;
        Object obj = this.a;
        if ((obj instanceof rlf) && ((rlf) obj).a && (gbcVar = this.n) != null) {
            rv rvVar = gbc.h;
            rv rvVar2 = gbc.f;
            Runnable runnable = (Runnable) gbcVar.get();
            if (runnable instanceof Thread) {
                nmf nmfVar = new nmf(gbcVar);
                nmf.a(nmfVar, Thread.currentThread());
                if (gbcVar.compareAndSet(runnable, nmfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) gbcVar.getAndSet(rvVar2)) == rvVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) gbcVar.getAndSet(rvVar2)) == rvVar) {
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
        gbc gbcVar = this.n;
        if (gbcVar != null) {
            gbcVar.run();
        }
        this.n = null;
    }
}
