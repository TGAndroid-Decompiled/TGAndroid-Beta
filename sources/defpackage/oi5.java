package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class oi5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final oi5 e;

    public oi5(Handler handler, boolean z) {
        oi5 oi5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            oi5Var = this;
        } else {
            oi5Var = new oi5(handler, true);
        }
        this.e = oi5Var;
    }

    @Override
    public final gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(a0cVar, j)) {
            return new ni5(this, a0cVar, (byte) 0);
        }
        f(jz2Var, a0cVar);
        return zs7.a;
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
        syd sydVar = new syd(wb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(sydVar, j)) {
            wb1Var.u(new l43(this, sydVar, (byte) 3));
        } else {
            f(wb1Var.e, sydVar);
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
        if (this.d && yv5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oi5) {
            oi5 oi5Var = (oi5) obj;
            if (oi5Var.c == this.c && oi5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
        if (mz5Var != null) {
            mz5Var.cancel(cancellationException);
        }
        pe3 pe3Var = dr3.a;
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
        oi5 oi5Var;
        String str;
        pe3 pe3Var = dr3.a;
        oi5 oi5Var2 = kn6.a;
        if (this == oi5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                oi5Var = oi5Var2.e;
            } catch (UnsupportedOperationException unused) {
                oi5Var = null;
            }
            if (this == oi5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return tg4.p(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
