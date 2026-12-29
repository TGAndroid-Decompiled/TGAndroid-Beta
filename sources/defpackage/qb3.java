package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;
public final class qb3 implements m55 {
    public final Context a;
    public final pb3 b;
    public nf3 c;
    public final xn2 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public k55 e = new jbi((byte) 17);
    public l55 f = new yji((byte) 17);
    public j55 g = new kp2((byte) 20);
    public Executor h = cs3.a;

    public qb3(Context context, pb3 pb3Var, xn2 xn2Var) {
        this.a = context;
        this.b = pb3Var;
        this.d = xn2Var;
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = agg.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            seh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            mw8 h = mw8.h(this.j, this.k);
            int b = zu5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            int i3 = 0;
            objArr[0] = h;
            gj9 o = fv5.o(1, objArr);
            gj9 gj9Var = gj9.e;
            xn2 xn2Var = this.d;
            if (xn2Var.c == 1) {
                i3 = 2;
            }
            this.c = nf3.j(this.a, o, gj9Var, xn2Var, i3);
        }
    }

    @Override
    public final void b() {
        this.f.s();
    }

    @Override
    public final void c(g55 g55Var, n55 n55Var, long j) {
        try {
            a(n55Var.c, n55Var.d);
            this.c.getClass();
            throw null;
        } catch (hef | p55 e) {
            this.h.execute(new og2(this, e, j, (byte) 20));
        }
    }

    @Override
    public final void d(n55 n55Var) {
        this.e.I(n55Var);
        this.e.C();
    }

    @Override
    public final void e(Executor executor, pg3 pg3Var) {
        this.g = pg3Var;
        this.h = executor;
    }

    @Override
    public final void f(d57 d57Var) {
        this.f = d57Var;
    }

    @Override
    public final void flush() {
        nf3 nf3Var = this.c;
        if (nf3Var != null) {
            nf3Var.flush();
        }
        this.e.F0();
        this.e.C();
    }

    @Override
    public final void g(k55 k55Var) {
        this.e = k55Var;
        k55Var.C();
    }

    @Override
    public final void release() {
        nf3 nf3Var = this.c;
        if (nf3Var != null) {
            nf3Var.release();
        }
        try {
            agg.d();
        } catch (p55 e) {
            throw new hef(e);
        }
    }
}
