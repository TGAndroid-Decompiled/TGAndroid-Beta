package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
public final class e4 extends dr4 implements Runnable {
    public qe6 n;
    public Object r;

    public static e4 o(qe6 qe6Var, fw4 fw4Var) {
        ?? obj = new Object();
        qe6Var.getClass();
        obj.n = qe6Var;
        obj.r = fw4Var;
        qe6Var.b(obj, mr3.a);
        return obj;
    }

    @Override
    public final void d() {
        boolean z;
        qe6 qe6Var = this.n;
        boolean z2 = false;
        if (qe6Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z2 = true;
            }
            qe6Var.cancel(z2);
        }
        this.n = null;
        this.r = null;
    }

    @Override
    public final String j() {
        String str;
        qe6 qe6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (qe6Var != null) {
            str = "inputFuture=[" + qe6Var + "], ";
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
        qe6 qe6Var = this.n;
        Object obj = this.r;
        boolean z2 = this.a instanceof i2;
        boolean z3 = true;
        if (qe6Var == null) {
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
        if (qe6Var.isCancelled()) {
            n(qe6Var);
            return;
        }
        try {
            try {
                Object apply = ((fw4) obj).apply(rye.a(qe6Var));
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
