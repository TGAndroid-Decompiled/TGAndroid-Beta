package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class jpc extends wu4 implements RunnableFuture {
    public volatile ipc n;

    public jpc(Callable callable) {
        this.n = new ipc(this, callable);
    }

    @Override
    public final void d() {
        ipc ipcVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (ipcVar = this.n) != null) {
            rw rwVar = ipc.e;
            rw rwVar2 = ipc.d;
            Runnable runnable = (Runnable) ipcVar.get();
            if (runnable instanceof Thread) {
                i36 i36Var = new i36(ipcVar);
                i36Var.a(Thread.currentThread());
                if (ipcVar.compareAndSet(runnable, i36Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final String j() {
        ipc ipcVar = this.n;
        if (ipcVar != null) {
            return "task=[" + ipcVar + "]";
        }
        return super.j();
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
