package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends ep4 implements Runnable {
    public bb6 n;
    public Object r;

    public static e4 o(bb6 bb6Var, cu4 cu4Var) {
        ?? obj = new Object();
        bb6Var.getClass();
        obj.n = bb6Var;
        obj.r = cu4Var;
        bb6Var.b(obj, sp3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        bb6 bb6Var = this.n;
        boolean z2 = false;
        if (bb6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            bb6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        bb6 bb6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (bb6Var != null) {
            str = "inputFuture=[" + bb6Var + "], ";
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
        bb6 bb6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (bb6Var == null) {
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
        if (bb6Var.isCancelled()) {
            n(bb6Var);
            return;
        }
        try {
            try {
                Object apply = ((cu4) obj).apply(bte.a(bb6Var));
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
