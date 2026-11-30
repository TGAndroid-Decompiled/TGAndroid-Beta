package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends io4 implements Runnable {
    public da6 n;
    public Object r;

    public static e4 o(da6 da6Var, gt4 gt4Var) {
        ?? obj = new Object();
        da6Var.getClass();
        obj.n = da6Var;
        obj.r = gt4Var;
        da6Var.b(obj, zo3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        da6 da6Var = this.n;
        boolean z2 = false;
        if (da6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            da6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        da6 da6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (da6Var != null) {
            str = "inputFuture=[" + da6Var + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + "]";
        } else if (j != null) {
            return str.concat(j);
        } else {
            return null;
        }
    }

    @Override
    public final void run() {
        boolean z;
        da6 da6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (da6Var == null) {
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
        if (da6Var.isCancelled()) {
            n(da6Var);
            return;
        }
        try {
            try {
                Object apply = ((gt4) obj).apply(zre.a(da6Var));
                this.r = null;
                l(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            m(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            m(e2.getCause());
        } catch (Exception e3) {
            m(e3);
        }
    }
}
