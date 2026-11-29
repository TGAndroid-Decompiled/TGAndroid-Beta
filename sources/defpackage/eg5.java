package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class eg5 extends vy2 implements ff3 {
    public final Handler c;
    public final boolean d;
    public final eg5 e;

    public eg5(Handler handler, boolean z) {
        eg5 eg5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            eg5Var = this;
        } else {
            eg5Var = new eg5(handler, true);
        }
        this.e = eg5Var;
    }

    @Override
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(pvbVar, j)) {
            return new dg5(this, pvbVar, (byte) 0);
        }
        f(sy2Var, pvbVar);
        return wo7.a;
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
        ttd ttdVar = new ttd(xb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ttdVar, j)) {
            xb1Var.u(new t33(this, ttdVar, (byte) 3));
        } else {
            f(xb1Var.e, ttdVar);
        }
    }

    @Override
    public final void c(sy2 sy2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(sy2Var, runnable);
        }
    }

    @Override
    public final boolean d(sy2 sy2Var) {
        if (this.d && pt5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eg5) {
            eg5 eg5Var = (eg5) obj;
            if (eg5Var.c == this.c && eg5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(sy2 sy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null) {
            ax5Var.cancel(cancellationException);
        }
        yd3 yd3Var = iq3.a;
        yc3.c.c(sy2Var, runnable);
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
        eg5 eg5Var;
        String str;
        yd3 yd3Var = iq3.a;
        eg5 eg5Var2 = zk6.a;
        if (this == eg5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                eg5Var = eg5Var2.e;
            } catch (UnsupportedOperationException unused) {
                eg5Var = null;
            }
            if (this == eg5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return te4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
