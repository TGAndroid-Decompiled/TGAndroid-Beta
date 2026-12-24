package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class il5 extends d03 implements og3 {
    public final Handler c;
    public final boolean d;
    public final il5 e;

    public il5(Handler handler, boolean z) {
        il5 il5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            il5Var = this;
        } else {
            il5Var = new il5(handler, true);
        }
        this.e = il5Var;
    }

    @Override
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(p5cVar, j)) {
            return new hl5(this, p5cVar, (byte) 0);
        }
        g(a03Var, p5cVar);
        return ew7.a;
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        y4e y4eVar = new y4e(gc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(y4eVar, j)) {
            gc1Var.u(new c53(this, y4eVar, (byte) 3));
        } else {
            g(gc1Var.e, y4eVar);
        }
    }

    @Override
    public final void d(a03 a03Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            g(a03Var, runnable);
        }
    }

    @Override
    public final boolean e(a03 a03Var) {
        if (this.d && ry5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof il5) {
            il5 il5Var = (il5) obj;
            if (il5Var.c == this.c && il5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g(a03 a03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        f26 f26Var = (f26) a03Var.get(nm5.c);
        if (f26Var != null) {
            f26Var.cancel(cancellationException);
        }
        if3 if3Var = es3.a;
        he3.c.d(a03Var, runnable);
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
        il5 il5Var;
        String str;
        if3 if3Var = es3.a;
        il5 il5Var2 = kq6.a;
        if (this == il5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                il5Var = il5Var2.e;
            } catch (UnsupportedOperationException unused) {
                il5Var = null;
            }
            if (this == il5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return ho4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
