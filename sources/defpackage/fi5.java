package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class fi5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final fi5 e;

    public fi5(Handler handler, boolean z) {
        fi5 fi5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            fi5Var = this;
        } else {
            fi5Var = new fi5(handler, true);
        }
        this.e = fi5Var;
    }

    @Override
    public final fr3 a(long j, lyb lybVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(lybVar, j)) {
            return new ei5(this, lybVar, (byte) 0);
        }
        f(jz2Var, lybVar);
        return mr7.a;
    }

    @Override
    public final void b(long j, vb1 vb1Var) {
        dxd dxdVar = new dxd(vb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dxdVar, j)) {
            vb1Var.u(new k43(this, dxdVar, (byte) 3));
        } else {
            f(vb1Var.e, dxdVar);
        }
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(jz2Var, runnable);
        }
    }

    @Override
    public final boolean d(jz2 jz2Var) {
        if (this.d && pv5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fi5) {
            fi5 fi5Var = (fi5) obj;
            if (fi5Var.c == this.c && fi5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
        if (bz5Var != null) {
            bz5Var.cancel(cancellationException);
        }
        pe3 pe3Var = cr3.a;
        pd3.c.c(jz2Var, runnable);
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
        fi5 fi5Var;
        String str;
        pe3 pe3Var = cr3.a;
        fi5 fi5Var2 = zm6.a;
        if (this == fi5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                fi5Var = fi5Var2.e;
            } catch (UnsupportedOperationException unused) {
                fi5Var = null;
            }
            if (this == fi5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return jg4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
