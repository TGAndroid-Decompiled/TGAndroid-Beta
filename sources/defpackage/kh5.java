package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class kh5 extends ty2 implements cf3 {
    public final Handler c;
    public final boolean d;
    public final kh5 e;

    public kh5(Handler handler, boolean z) {
        kh5 kh5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            kh5Var = this;
        } else {
            kh5Var = new kh5(handler, true);
        }
        this.e = kh5Var;
    }

    @Override
    public final kq3 a(long j, nxb nxbVar, qy2 qy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(nxbVar, j)) {
            return new jh5(this, nxbVar, (byte) 0);
        }
        f(qy2Var, nxbVar);
        return sq7.a;
    }

    @Override
    public final void b(long j, jb1 jb1Var) {
        awd awdVar = new awd(jb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(awdVar, j)) {
            jb1Var.u(new r33(this, awdVar, (byte) 3));
        } else {
            f(jb1Var.e, awdVar);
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
        if (this.d && uu5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kh5) {
            kh5 kh5Var = (kh5) obj;
            if (kh5Var.c == this.c && kh5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(qy2 qy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null) {
            gy5Var.cancel(cancellationException);
        }
        wd3 wd3Var = hq3.a;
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
        kh5 kh5Var;
        String str;
        wd3 wd3Var = hq3.a;
        kh5 kh5Var2 = fm6.a;
        if (this == kh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                kh5Var = kh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                kh5Var = null;
            }
            if (this == kh5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return nf4.p(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
