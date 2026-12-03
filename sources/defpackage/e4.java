package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends zp4 implements Runnable {
    public wb6 n;
    public Object r;

    public static e4 o(wb6 wb6Var, xu4 xu4Var) {
        ?? obj = new Object();
        wb6Var.getClass();
        obj.n = wb6Var;
        obj.r = xu4Var;
        wb6Var.b(obj, oq3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        wb6 wb6Var = this.n;
        boolean z2 = false;
        if (wb6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            wb6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        wb6 wb6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (wb6Var != null) {
            str = "inputFuture=[" + wb6Var + "], ";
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
        wb6 wb6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (wb6Var == null) {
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
        if (wb6Var.isCancelled()) {
            n(wb6Var);
            return;
        }
        try {
            try {
                Object apply = ((xu4) obj).apply(due.a(wb6Var));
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
