package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends xp4 implements Runnable {
    public ub6 n;
    public Object r;

    public static e4 o(ub6 ub6Var, vu4 vu4Var) {
        ?? obj = new Object();
        ub6Var.getClass();
        obj.n = ub6Var;
        obj.r = vu4Var;
        ub6Var.b(obj, nq3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        ub6 ub6Var = this.n;
        boolean z2 = false;
        if (ub6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            ub6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        ub6 ub6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (ub6Var != null) {
            str = "inputFuture=[" + ub6Var + "], ";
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
        ub6 ub6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (ub6Var == null) {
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
        if (ub6Var.isCancelled()) {
            n(ub6Var);
            return;
        }
        try {
            try {
                Object apply = ((vu4) obj).apply(due.a(ub6Var));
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
