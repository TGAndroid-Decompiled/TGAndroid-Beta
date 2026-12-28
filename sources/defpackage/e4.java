package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends wr4 implements Runnable {
    public se6 n;
    public Object r;

    public static e4 o(se6 se6Var, gx4 gx4Var) {
        ?? obj = new Object();
        se6Var.getClass();
        obj.n = se6Var;
        obj.r = gx4Var;
        se6Var.b(obj, bs3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        se6 se6Var = this.n;
        boolean z2 = false;
        if (se6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            se6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        se6 se6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (se6Var != null) {
            str = "inputFuture=[" + se6Var + "], ";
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
        se6 se6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (se6Var == null) {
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
        if (se6Var.isCancelled()) {
            n(se6Var);
            return;
        }
        try {
            try {
                Object apply = ((gx4) obj).apply(bmh.a(se6Var));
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
