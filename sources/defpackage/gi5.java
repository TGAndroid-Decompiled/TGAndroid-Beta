package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class gi5 extends nz2 implements wf3 {
    public final Handler c;
    public final boolean d;
    public final gi5 e;

    public gi5(Handler handler, boolean z) {
        gi5 gi5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            gi5Var = this;
        } else {
            gi5Var = new gi5(handler, true);
        }
        this.e = gi5Var;
    }

    @Override
    public final gr3 a(long j, kyb kybVar, kz2 kz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(kybVar, j)) {
            return new fi5(this, kybVar, (byte) 0);
        }
        f(kz2Var, kybVar);
        return mr7.a;
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
        cxd cxdVar = new cxd(wb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(cxdVar, j)) {
            wb1Var.u(new l43(this, cxdVar, (byte) 3));
        } else {
            f(wb1Var.e, cxdVar);
        }
    }

    @Override
    public final void c(kz2 kz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(kz2Var, runnable);
        }
    }

    @Override
    public final boolean d(kz2 kz2Var) {
        if (this.d && qv5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gi5) {
            gi5 gi5Var = (gi5) obj;
            if (gi5Var.c == this.c && gi5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(kz2 kz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
        if (cz5Var != null) {
            cz5Var.cancel(cancellationException);
        }
        qe3 qe3Var = dr3.a;
        qd3.c.c(kz2Var, runnable);
    }

    public final int hashCode() {
        int i;
        int identityHashCode = System.identityHashCode(this.c);
        if (this.d) {
            i = 1231;
        } else {
            i = 1237;
        }
        return identityHashCode ^ i;
    }

    @Override
    public final String toString() {
        gi5 gi5Var;
        String str;
        qe3 qe3Var = dr3.a;
        gi5 gi5Var2 = an6.a;
        if (this == gi5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                gi5Var = gi5Var2.e;
            } catch (UnsupportedOperationException unused) {
                gi5Var = null;
            }
            if (this == gi5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return en4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
