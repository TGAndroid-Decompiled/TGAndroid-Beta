package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends jq4 implements Runnable {
    public lc6 n;
    public Object r;

    public static e4 o(lc6 lc6Var, kv4 kv4Var) {
        ?? obj = new Object();
        lc6Var.getClass();
        obj.n = lc6Var;
        obj.r = kv4Var;
        lc6Var.b(obj, tq3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        lc6 lc6Var = this.n;
        boolean z2 = false;
        if (lc6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            lc6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        lc6 lc6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (lc6Var != null) {
            str = "inputFuture=[" + lc6Var + "], ";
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
        lc6 lc6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (lc6Var == null) {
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
        if (lc6Var.isCancelled()) {
            n(lc6Var);
            return;
        }
        try {
            try {
                Object apply = ((kv4) obj).apply(yve.a(lc6Var));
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
