package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class vdc extends hq4 implements RunnableFuture {
    public volatile udc n;

    public vdc(Callable callable) {
        this.n = new udc(this, callable);
    }

    @Override
    public final void d() {
        udc udcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (udcVar = this.n) != null) {
            fw fwVar = udc.e;
            fw fwVar2 = udc.d;
            Runnable runnable = (Runnable) udcVar.get();
            if (runnable instanceof Thread) {
                xv5 xv5Var = new xv5(udcVar);
                xv5Var.a(Thread.currentThread());
                if (udcVar.compareAndSet(runnable, xv5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) udcVar.getAndSet(fwVar2)) == fwVar) {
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
        udc udcVar = this.n;
        if (udcVar != null) {
            return "task=[" + udcVar + "]";
        }
        return super.j();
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
