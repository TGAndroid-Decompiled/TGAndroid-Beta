package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class nbc extends ep4 implements RunnableFuture {
    public volatile mbc n;

    public nbc(Callable callable) {
        this.n = new mbc(this, callable);
    }

    @Override
    public final void d() {
        mbc mbcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (mbcVar = this.n) != null) {
            rv rvVar = mbc.e;
            rv rvVar2 = mbc.d;
            Runnable runnable = (Runnable) mbcVar.get();
            if (runnable instanceof Thread) {
                tu5 tu5Var = new tu5(mbcVar);
                tu5Var.a(Thread.currentThread());
                if (mbcVar.compareAndSet(runnable, tu5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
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
        mbc mbcVar = this.n;
        if (mbcVar != null) {
            return "task=[" + mbcVar + "]";
        }
        return super.j();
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
