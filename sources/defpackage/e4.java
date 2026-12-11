package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends nq4 implements Runnable {
    public pd6 n;
    public Object r;

    public static e4 o(pd6 pd6Var, nv4 nv4Var) {
        ?? obj = new Object();
        pd6Var.getClass();
        obj.n = pd6Var;
        obj.r = nv4Var;
        pd6Var.b(obj, vq3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        pd6 pd6Var = this.n;
        boolean z2 = false;
        if (pd6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            pd6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        pd6 pd6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (pd6Var != null) {
            str = "inputFuture=[" + pd6Var + "], ";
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
        pd6 pd6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (pd6Var == null) {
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
        if (pd6Var.isCancelled()) {
            n(pd6Var);
            return;
        }
        try {
            try {
                Object apply = ((nv4) obj).apply(jwe.a(pd6Var));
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
