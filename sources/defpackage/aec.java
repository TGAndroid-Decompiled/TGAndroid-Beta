package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class aec extends jq4 implements RunnableFuture {
    public volatile zdc n;

    public aec(Callable callable) {
        this.n = new zdc(this, callable);
    }

    @Override
    public final void d() {
        zdc zdcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (zdcVar = this.n) != null) {
            kw kwVar = zdc.e;
            kw kwVar2 = zdc.d;
            Runnable runnable = (Runnable) zdcVar.get();
            if (runnable instanceof Thread) {
                cw5 cw5Var = new cw5(zdcVar);
                cw5Var.a(Thread.currentThread());
                if (zdcVar.compareAndSet(runnable, cw5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) zdcVar.getAndSet(kwVar2)) == kwVar) {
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
        zdc zdcVar = this.n;
        if (zdcVar != null) {
            return "task=[" + zdcVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        zdc zdcVar = this.n;
        if (zdcVar != null) {
            zdcVar.run();
        }
        this.n = null;
    }
}
