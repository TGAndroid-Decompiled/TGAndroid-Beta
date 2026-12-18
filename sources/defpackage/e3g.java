package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class e3g extends v1g implements RunnableFuture {
    public volatile ipc n;

    public e3g(Callable callable) {
        this.n = new ipc(this, callable);
    }

    @Override
    public final String a() {
        ipc ipcVar = this.n;
        if (ipcVar != null) {
            return ny6.m("task=[", ipcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        ipc ipcVar;
        Object obj = this.a;
        if ((obj instanceof n1g) && ((n1g) obj).a && (ipcVar = this.n) != null) {
            rw rwVar = ipc.h;
            rw rwVar2 = ipc.f;
            Runnable runnable = (Runnable) ipcVar.get();
            if (runnable instanceof Thread) {
                j2g j2gVar = new j2g(ipcVar);
                j2g.a(j2gVar, Thread.currentThread());
                if (ipcVar.compareAndSet(runnable, j2gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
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
        ipc ipcVar = this.n;
        if (ipcVar != null) {
            ipcVar.run();
        }
        this.n = null;
    }
}
