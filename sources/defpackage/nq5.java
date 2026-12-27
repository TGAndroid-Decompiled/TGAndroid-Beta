package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class nq5 extends f23 implements bk3 {
    public final Handler c;
    public final boolean d;
    public final nq5 e;

    public nq5(Handler handler, boolean z) {
        nq5 nq5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            nq5Var = this;
        } else {
            nq5Var = new nq5(handler, true);
        }
        this.e = nq5Var;
    }

    @Override
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(rwdVar, j)) {
            return new mq5(this, rwdVar, (byte) 0);
        }
        i(c23Var, rwdVar);
        return k28.a;
    }

    @Override
    public final void b(long j, td1 td1Var) {
        sxf sxfVar = new sxf(td1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(sxfVar, j)) {
            td1Var.u(new f73(this, sxfVar, (byte) 3));
        } else {
            i(td1Var.e, sxfVar);
        }
    }

    @Override
    public final void d(c23 c23Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(c23Var, runnable);
        }
    }

    @Override
    public final boolean e(c23 c23Var) {
        if (this.d && i46.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nq5) {
            nq5 nq5Var = (nq5) obj;
            if (nq5Var.c == this.c && nq5Var.d == this.d) {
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

    public final void i(c23 c23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null) {
            z76Var.cancel(cancellationException);
        }
        di3 di3Var = rv3.a;
        ch3.c.d(c23Var, runnable);
    }

    @Override
    public final String toString() {
        nq5 nq5Var;
        String str;
        di3 di3Var = rv3.a;
        nq5 nq5Var2 = fw6.a;
        if (this == nq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                nq5Var = nq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                nq5Var = null;
            }
            if (this == nq5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return kl4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
