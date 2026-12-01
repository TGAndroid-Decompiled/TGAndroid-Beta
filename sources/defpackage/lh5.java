package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class lh5 extends ty2 implements cf3 {
    public final Handler c;
    public final boolean d;
    public final lh5 e;

    public lh5(Handler handler, boolean z) {
        lh5 lh5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            lh5Var = this;
        } else {
            lh5Var = new lh5(handler, true);
        }
        this.e = lh5Var;
    }

    @Override
    public final lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(qxbVar, j)) {
            return new kh5(this, qxbVar, (byte) 0);
        }
        f(qy2Var, qxbVar);
        return vq7.a;
    }

    @Override
    public final void b(long j, jb1 jb1Var) {
        dwd dwdVar = new dwd(jb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dwdVar, j)) {
            jb1Var.u(new r33(this, dwdVar, (byte) 3));
        } else {
            f(jb1Var.e, dwdVar);
        }
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(qy2Var, runnable);
        }
    }

    @Override
    public final boolean d(qy2 qy2Var) {
        if (this.d && vu5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lh5) {
            lh5 lh5Var = (lh5) obj;
            if (lh5Var.c == this.c && lh5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(qy2 qy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
        if (hy5Var != null) {
            hy5Var.cancel(cancellationException);
        }
        wd3 wd3Var = iq3.a;
        wc3.c.c(qy2Var, runnable);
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
        lh5 lh5Var;
        String str;
        wd3 wd3Var = iq3.a;
        lh5 lh5Var2 = gm6.a;
        if (this == lh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                lh5Var = lh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                lh5Var = null;
            }
            if (this == lh5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return of4.p(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
