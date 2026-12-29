package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends xr4 implements Runnable {
    public we6 n;
    public Object r;

    public static e4 o(we6 we6Var, hx4 hx4Var) {
        ?? obj = new Object();
        we6Var.getClass();
        obj.n = we6Var;
        obj.r = hx4Var;
        we6Var.b(obj, cs3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        we6 we6Var = this.n;
        boolean z2 = false;
        if (we6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            we6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        we6 we6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (we6Var != null) {
            str = "inputFuture=[" + we6Var + "], ";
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
        we6 we6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (we6Var == null) {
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
        if (we6Var.isCancelled()) {
            n(we6Var);
            return;
        }
        try {
            try {
                Object apply = ((hx4) obj).apply(uph.a(we6Var));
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
