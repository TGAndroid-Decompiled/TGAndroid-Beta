package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends do4 implements Runnable {
    public a96 n;
    public Object r;

    public static e4 o(a96 a96Var, bt4 bt4Var) {
        ?? obj = new Object();
        a96Var.getClass();
        obj.n = a96Var;
        obj.r = bt4Var;
        a96Var.b(obj, wo3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        a96 a96Var = this.n;
        boolean z2 = false;
        if (a96Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            a96Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        a96 a96Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (a96Var != null) {
            str = "inputFuture=[" + a96Var + "], ";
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
        a96 a96Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (a96Var == null) {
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
        if (a96Var.isCancelled()) {
            n(a96Var);
            return;
        }
        try {
            try {
                Object apply = ((bt4) obj).apply(cqe.a(a96Var));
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
