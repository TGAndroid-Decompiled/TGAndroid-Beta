package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends yv4 implements Runnable {
    public bl6 n;
    public Object r;

    public static e4 o(bl6 bl6Var, k15 k15Var) {
        ?? obj = new Object();
        bl6Var.getClass();
        obj.n = bl6Var;
        obj.r = k15Var;
        bl6Var.b(obj, gv3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        bl6 bl6Var = this.n;
        boolean z2 = false;
        if (bl6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            bl6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        bl6 bl6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (bl6Var != null) {
            str = "inputFuture=[" + bl6Var + "], ";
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
        bl6 bl6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (bl6Var == null) {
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
        if (bl6Var.isCancelled()) {
            n(bl6Var);
            return;
        }
        try {
            try {
                Object apply = ((k15) obj).apply(vaf.a(bl6Var));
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
