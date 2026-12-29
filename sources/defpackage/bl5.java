package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class bl5 extends mz2 implements hh3 {
    public final Handler c;
    public final boolean d;
    public final bl5 e;

    public bl5(Handler handler, boolean z) {
        bl5 bl5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            bl5Var = this;
        } else {
            bl5Var = new bl5(handler, true);
        }
        this.e = bl5Var;
    }

    @Override
    public final us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(uqeVar, j)) {
            return new al5(this, uqeVar, (byte) 0);
        }
        i(jz2Var, uqeVar);
        return lw7.a;
    }

    @Override
    public final void b(long j, mc1 mc1Var) {
        trg trgVar = new trg(mc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(trgVar, j)) {
            mc1Var.u(new j43(this, trgVar, (byte) 3));
        } else {
            i(mc1Var.e, trgVar);
        }
    }

    @Override
    public final void d(jz2 jz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(jz2Var, runnable);
        }
    }

    @Override
    public final boolean e(jz2 jz2Var) {
        if (this.d && vy5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bl5) {
            bl5 bl5Var = (bl5) obj;
            if (bl5Var.c == this.c && bl5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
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

    public final void i(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null) {
            i26Var.cancel(cancellationException);
        }
        kf3 kf3Var = rs3.a;
        ie3.c.d(jz2Var, runnable);
    }

    @Override
    public final String toString() {
        bl5 bl5Var;
        String str;
        kf3 kf3Var = rs3.a;
        bl5 bl5Var2 = sq6.a;
        if (this == bl5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                bl5Var = bl5Var2.e;
            } catch (UnsupportedOperationException unused) {
                bl5Var = null;
            }
            if (this == bl5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return sh4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
