package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class sk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final sk5 e;

    public sk5(Handler handler, boolean z) {
        sk5 sk5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            sk5Var = this;
        } else {
            sk5Var = new sk5(handler, true);
        }
        this.e = sk5Var;
    }

    @Override
    public final bs3 a(long j, n2c n2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(n2cVar, j)) {
            return new rk5(this, n2cVar, (byte) 0);
        }
        f(d03Var, n2cVar);
        return vu7.a;
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
        b1e b1eVar = new b1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(b1eVar, j)) {
            jc1Var.u(new g53(this, b1eVar, (byte) 3));
        } else {
            f(jc1Var.e, b1eVar);
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(d03Var, runnable);
        }
    }

    @Override
    public final boolean d(d03 d03Var) {
        if (this.d && by5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sk5) {
            sk5 sk5Var = (sk5) obj;
            if (sk5Var.c == this.c && sk5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        p16 p16Var = (p16) d03Var.get(xl5.c);
        if (p16Var != null) {
            p16Var.cancel(cancellationException);
        }
        mf3 mf3Var = yr3.a;
        me3.c.c(d03Var, runnable);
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
        sk5 sk5Var;
        String str;
        mf3 mf3Var = yr3.a;
        sk5 sk5Var2 = qp6.a;
        if (this == sk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                sk5Var = sk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                sk5Var = null;
            }
            if (this == sk5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return go4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
