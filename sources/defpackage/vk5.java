package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class vk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final vk5 e;

    public vk5(Handler handler, boolean z) {
        vk5 vk5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            vk5Var = this;
        } else {
            vk5Var = new vk5(handler, true);
        }
        this.e = vk5Var;
    }

    @Override
    public final es3 a(long j, x2c x2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(x2cVar, j)) {
            return new uk5(this, x2cVar, (byte) 0);
        }
        f(d03Var, x2cVar);
        return zu7.a;
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
        n1e n1eVar = new n1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(n1eVar, j)) {
            jc1Var.u(new g53(this, n1eVar, (byte) 3));
        } else {
            f(jc1Var.e, n1eVar);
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
        if (this.d && ey5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vk5) {
            vk5 vk5Var = (vk5) obj;
            if (vk5Var.c == this.c && vk5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null) {
            s16Var.cancel(cancellationException);
        }
        mf3 mf3Var = bs3.a;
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
        vk5 vk5Var;
        String str;
        mf3 mf3Var = bs3.a;
        vk5 vk5Var2 = tp6.a;
        if (this == vk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                vk5Var = vk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                vk5Var = null;
            }
            if (this == vk5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return jo4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
