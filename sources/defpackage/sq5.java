package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class sq5 extends l23 implements ik3 {
    public final Handler c;
    public final boolean d;
    public final sq5 e;

    public sq5(Handler handler, boolean z) {
        sq5 sq5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            sq5Var = this;
        } else {
            sq5Var = new sq5(handler, true);
        }
        this.e = sq5Var;
    }

    @Override
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dccVar, j)) {
            return new rq5(this, dccVar, (byte) 0);
        }
        i(i23Var, dccVar);
        return c28.a;
    }

    @Override
    public final void b(long j, xd1 xd1Var) {
        dde ddeVar = new dde(xd1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ddeVar, j)) {
            xd1Var.u(new m73(this, ddeVar, (byte) 3));
        } else {
            i(xd1Var.e, ddeVar);
        }
    }

    @Override
    public final void d(i23 i23Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(i23Var, runnable);
        }
    }

    @Override
    public final boolean e(i23 i23Var) {
        if (this.d && n46.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sq5) {
            sq5 sq5Var = (sq5) obj;
            if (sq5Var.c == this.c && sq5Var.d == this.d) {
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

    public final void i(i23 i23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        e86 e86Var = (e86) i23Var.get(zt7.b);
        if (e86Var != null) {
            e86Var.cancel(cancellationException);
        }
        ki3 ki3Var = vv3.a;
        ih3.c.d(i23Var, runnable);
    }

    @Override
    public final String toString() {
        sq5 sq5Var;
        String str;
        ki3 ki3Var = vv3.a;
        sq5 sq5Var2 = jw6.a;
        if (this == sq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                sq5Var = sq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                sq5Var = null;
            }
            if (this == sq5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return pl4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
