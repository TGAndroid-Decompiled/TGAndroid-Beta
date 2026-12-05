package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends hq4 implements Runnable {
    public gc6 n;
    public Object r;

    public static e4 o(gc6 gc6Var, fv4 fv4Var) {
        ?? obj = new Object();
        gc6Var.getClass();
        obj.n = gc6Var;
        obj.r = fv4Var;
        gc6Var.b(obj, oq3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        gc6 gc6Var = this.n;
        boolean z2 = false;
        if (gc6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            gc6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        gc6 gc6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (gc6Var != null) {
            str = "inputFuture=[" + gc6Var + "], ";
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
        gc6 gc6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (gc6Var == null) {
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
        if (gc6Var.isCancelled()) {
            n(gc6Var);
            return;
        }
        try {
            try {
                Object apply = ((fv4) obj).apply(tve.a(gc6Var));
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
