package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class jf5 extends yx2 implements ee3 {
    public final Handler c;
    public final boolean d;
    public final jf5 e;

    public jf5(Handler handler, boolean z) {
        jf5 jf5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            jf5Var = this;
        } else {
            jf5Var = new jf5(handler, true);
        }
        this.e = jf5Var;
    }

    @Override
    public final op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dvbVar, j)) {
            return new if5(this, dvbVar, (byte) 0);
        }
        f(vx2Var, dvbVar);
        return mo7.a;
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        ftd ftdVar = new ftd(xa1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ftdVar, j)) {
            xa1Var.u(new v23(this, ftdVar, (byte) 3));
        } else {
            f(xa1Var.e, ftdVar);
        }
    }

    @Override
    public final void c(vx2 vx2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(vx2Var, runnable);
        }
    }

    @Override
    public final boolean d(vx2 vx2Var) {
        if (this.d && us5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jf5) {
            jf5 jf5Var = (jf5) obj;
            if (jf5Var.c == this.c && jf5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(vx2 vx2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        fw5 fw5Var = (fw5) vx2Var.get(og5.c);
        if (fw5Var != null) {
            fw5Var.cancel(cancellationException);
        }
        zc3 zc3Var = lp3.a;
        zb3.c.c(vx2Var, runnable);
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
        jf5 jf5Var;
        String str;
        zc3 zc3Var = lp3.a;
        jf5 jf5Var2 = ek6.a;
        if (this == jf5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                jf5Var = jf5Var2.e;
            } catch (UnsupportedOperationException unused) {
                jf5Var = null;
            }
            if (this == jf5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return me4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
