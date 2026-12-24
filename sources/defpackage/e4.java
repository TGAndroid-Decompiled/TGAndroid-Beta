package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends aw4 implements Runnable {
    public dl6 n;
    public Object r;

    public static e4 o(dl6 dl6Var, m15 m15Var) {
        ?? obj = new Object();
        dl6Var.getClass();
        obj.n = dl6Var;
        obj.r = m15Var;
        dl6Var.b(obj, iv3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        dl6 dl6Var = this.n;
        boolean z2 = false;
        if (dl6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            dl6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        dl6 dl6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (dl6Var != null) {
            str = "inputFuture=[" + dl6Var + "], ";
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
        dl6 dl6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (dl6Var == null) {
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
        if (dl6Var.isCancelled()) {
            n(dl6Var);
            return;
        }
        try {
            try {
                Object apply = ((m15) obj).apply(ybf.a(dl6Var));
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
