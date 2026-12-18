package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class pp5 extends l13 implements fj3 {
    public final Handler c;
    public final boolean d;
    public final pp5 e;

    public pp5(Handler handler, boolean z) {
        pp5 pp5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            pp5Var = this;
        } else {
            pp5Var = new pp5(handler, true);
        }
        this.e = pp5Var;
    }

    @Override
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ibcVar, j)) {
            return new op5(this, ibcVar, (byte) 0);
        }
        h(i13Var, ibcVar);
        return b18.a;
    }

    @Override
    public final void b(long j, ad1 ad1Var) {
        vbe vbeVar = new vbe(ad1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(vbeVar, j)) {
            ad1Var.u(new k63(this, vbeVar, (byte) 3));
        } else {
            h(ad1Var.e, vbeVar);
        }
    }

    @Override
    public final void c(i13 i13Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            h(i13Var, runnable);
        }
    }

    @Override
    public final boolean d(i13 i13Var) {
        if (this.d && j36.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pp5) {
            pp5 pp5Var = (pp5) obj;
            if (pp5Var.c == this.c && pp5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(i13 i13Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        z66 z66Var = (z66) i13Var.get(bt7.b);
        if (z66Var != null) {
            z66Var.cancel(cancellationException);
        }
        ih3 ih3Var = qu3.a;
        gg3.c.c(i13Var, runnable);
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
        pp5 pp5Var;
        String str;
        ih3 ih3Var = qu3.a;
        pp5 pp5Var2 = cv6.a;
        if (this == pp5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                pp5Var = pp5Var2.e;
            } catch (UnsupportedOperationException unused) {
                pp5Var = null;
            }
            if (this == pp5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return nk4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
