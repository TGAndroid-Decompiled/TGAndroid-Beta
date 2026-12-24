package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends cr4 implements Runnable {
    public cf6 n;
    public Object r;

    public static e4 o(cf6 cf6Var, kw4 kw4Var) {
        ?? obj = new Object();
        cf6Var.getClass();
        obj.n = cf6Var;
        obj.r = kw4Var;
        cf6Var.b(obj, pr3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        cf6 cf6Var = this.n;
        boolean z2 = false;
        if (cf6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            cf6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        cf6 cf6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (cf6Var != null) {
            str = "inputFuture=[" + cf6Var + "], ";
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
        cf6 cf6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (cf6Var == null) {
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
        if (cf6Var.isCancelled()) {
            n(cf6Var);
            return;
        }
        try {
            try {
                Object apply = ((kw4) obj).apply(v1f.a(cf6Var));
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
