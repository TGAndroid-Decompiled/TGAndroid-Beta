package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class g4 extends lp4 implements Runnable {
    public ib6 n;
    public Object r;

    public static g4 p(ib6 ib6Var, ru4 ru4Var) {
        ?? obj = new Object();
        ib6Var.getClass();
        obj.n = ib6Var;
        obj.r = ru4Var;
        ib6Var.b(obj, mq3.a);
        return obj;
    }

    @Override
    public final void f() {
        boolean z;
        ib6 ib6Var = this.n;
        boolean z2 = false;
        if (ib6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            ib6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String l() {
        String str;
        ib6 ib6Var = this.n;
        Object obj = this.r;
        String l = super.l();
        if (ib6Var != null) {
            str = "inputFuture=[" + ib6Var + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + "]";
        } else if (l != null) {
            return str.concat(l);
        } else {
            return null;
        }
    }

    @Override
    public final void run() {
        boolean z;
        ib6 ib6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (ib6Var == null) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z2 | z;
        if (obj != null) {
            z3 = false;
        }
        if (z4 | z3) {
            return;
        }
        this.n = null;
        if (ib6Var.isCancelled()) {
            o(ib6Var);
            return;
        }
        try {
            try {
                Object apply = ((ru4) obj).apply(hyh.a(ib6Var));
                this.r = null;
                m(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    n(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            n(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            n(e2.getCause());
        } catch (Exception e3) {
            n(e3);
        }
    }
}
