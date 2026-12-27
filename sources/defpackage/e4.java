package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends uv4 implements Runnable {
    public xk6 n;
    public Object r;

    public static e4 o(xk6 xk6Var, g15 g15Var) {
        ?? obj = new Object();
        xk6Var.getClass();
        obj.n = xk6Var;
        obj.r = g15Var;
        xk6Var.b(obj, cv3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        xk6 xk6Var = this.n;
        boolean z2 = false;
        if (xk6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            xk6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        xk6 xk6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (xk6Var != null) {
            str = "inputFuture=[" + xk6Var + "], ";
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
        xk6 xk6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (xk6Var == null) {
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
        if (xk6Var.isCancelled()) {
            n(xk6Var);
            return;
        }
        try {
            try {
                Object apply = ((g15) obj).apply(kvg.a(xk6Var));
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
