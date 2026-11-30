package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class ng5 extends ay2 implements he3 {
    public final Handler c;
    public final boolean d;
    public final ng5 e;

    public ng5(Handler handler, boolean z) {
        ng5 ng5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            ng5Var = this;
        } else {
            ng5Var = new ng5(handler, true);
        }
        this.e = ng5Var;
    }

    @Override
    public final rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(kwbVar, j)) {
            return new mg5(this, kwbVar, (byte) 0);
        }
        f(xx2Var, kwbVar);
        return tp7.a;
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        avd avdVar = new avd(xa1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(avdVar, j)) {
            xa1Var.u(new x23(this, avdVar, (byte) 3));
        } else {
            f(xa1Var.e, avdVar);
        }
    }

    @Override
    public final void c(xx2 xx2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(xx2Var, runnable);
        }
    }

    @Override
    public final boolean d(xx2 xx2Var) {
        if (this.d && xt5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ng5) {
            ng5 ng5Var = (ng5) obj;
            if (ng5Var.c == this.c && ng5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(xx2 xx2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null) {
            ix5Var.cancel(cancellationException);
        }
        cd3 cd3Var = op3.a;
        cc3.c.c(xx2Var, runnable);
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
        ng5 ng5Var;
        String str;
        cd3 cd3Var = op3.a;
        ng5 ng5Var2 = il6.a;
        if (this == ng5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ng5Var = ng5Var2.e;
            } catch (UnsupportedOperationException unused) {
                ng5Var = null;
            }
            if (this == ng5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return se4.p(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
