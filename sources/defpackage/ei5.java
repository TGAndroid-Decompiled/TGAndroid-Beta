package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class ei5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final ei5 e;

    public ei5(Handler handler, boolean z) {
        ei5 ei5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            ei5Var = this;
        } else {
            ei5Var = new ei5(handler, true);
        }
        this.e = ei5Var;
    }

    @Override
    public final fr3 a(long j, kyb kybVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(kybVar, j)) {
            return new di5(this, kybVar, (byte) 0);
        }
        f(jz2Var, kybVar);
        return lr7.a;
    }

    @Override
    public final void b(long j, vb1 vb1Var) {
        cxd cxdVar = new cxd(vb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(cxdVar, j)) {
            vb1Var.u(new k43(this, cxdVar, (byte) 3));
        } else {
            f(vb1Var.e, cxdVar);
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
        if (this.d && ov5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ei5) {
            ei5 ei5Var = (ei5) obj;
            if (ei5Var.c == this.c && ei5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null) {
            az5Var.cancel(cancellationException);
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
        ei5 ei5Var;
        String str;
        pe3 pe3Var = cr3.a;
        ei5 ei5Var2 = ym6.a;
        if (this == ei5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ei5Var = ei5Var2.e;
            } catch (UnsupportedOperationException unused) {
                ei5Var = null;
            }
            if (this == ei5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return ig4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
