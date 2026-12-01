package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class mnf extends dmf implements RunnableFuture {
    public volatile mbc n;

    public mnf(Callable callable) {
        this.n = new mbc(this, callable);
    }

    @Override
    public final String a() {
        mbc mbcVar = this.n;
        if (mbcVar != null) {
            return rw6.o("task=[", mbcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        mbc mbcVar;
        Object obj = this.a;
        if ((obj instanceof vlf) && ((vlf) obj).a && (mbcVar = this.n) != null) {
            rv rvVar = mbc.h;
            rv rvVar2 = mbc.f;
            Runnable runnable = (Runnable) mbcVar.get();
            if (runnable instanceof Thread) {
                rmf rmfVar = new rmf(mbcVar);
                rmf.a(rmfVar, Thread.currentThread());
                if (mbcVar.compareAndSet(runnable, rmfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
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
        mbc mbcVar = this.n;
        if (mbcVar != null) {
            mbcVar.run();
        }
        this.n = null;
    }
}
