package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends wu4 implements Runnable {
    public uj6 n;
    public Object r;

    public static e4 o(uj6 uj6Var, h05 h05Var) {
        ?? obj = new Object();
        uj6Var.getClass();
        obj.n = uj6Var;
        obj.r = h05Var;
        uj6Var.b(obj, bu3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        uj6 uj6Var = this.n;
        boolean z2 = false;
        if (uj6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z2 = true;
            }
            uj6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        uj6 uj6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (uj6Var != null) {
            str = "inputFuture=[" + uj6Var + "], ";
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
        uj6 uj6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof h2;
        boolean z3 = true;
        if (uj6Var == null) {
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
        if (uj6Var.isCancelled()) {
            n(uj6Var);
            return;
        }
        try {
            try {
                Object apply = ((h05) obj).apply(l9f.a(uj6Var));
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
