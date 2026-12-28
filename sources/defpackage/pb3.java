package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;
public final class pb3 implements l55 {
    public final Context a;
    public final ob3 b;
    public mf3 c;
    public final wn2 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public j55 e = new q7i((byte) 17);
    public k55 f = new egi((byte) 17);
    public i55 g = new jp2((byte) 20);
    public Executor h = bs3.a;

    public pb3(Context context, ob3 ob3Var, wn2 wn2Var) {
        this.a = context;
        this.b = ob3Var;
        this.d = wn2Var;
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = ncg.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            ebh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            tu8 h = tu8.h(this.j, this.k);
            int b = xu5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            int i3 = 0;
            objArr[0] = h;
            oh9 o = dv5.o(1, objArr);
            oh9 oh9Var = oh9.e;
            wn2 wn2Var = this.d;
            if (wn2Var.c == 1) {
                i3 = 2;
            }
            this.c = mf3.j(this.a, o, oh9Var, wn2Var, i3);
        }
    }

    @Override
    public final void b() {
        this.f.s();
    }

    @Override
    public final void c(f55 f55Var, m55 m55Var, long j) {
        try {
            a(m55Var.c, m55Var.d);
            this.c.getClass();
            throw null;
        } catch (laf | o55 e) {
            this.h.execute(new ng2(this, e, j, (byte) 20));
        }
    }

    @Override
    public final void d(m55 m55Var) {
        this.e.I(m55Var);
        this.e.C();
    }

    @Override
    public final void e(Executor executor, og3 og3Var) {
        this.g = og3Var;
        this.h = executor;
    }

    @Override
    public final void f(w37 w37Var) {
        this.f = w37Var;
    }

    @Override
    public final void flush() {
        mf3 mf3Var = this.c;
        if (mf3Var != null) {
            mf3Var.flush();
        }
        this.e.E0();
        this.e.C();
    }

    @Override
    public final void g(j55 j55Var) {
        this.e = j55Var;
        j55Var.C();
    }

    @Override
    public final void release() {
        mf3 mf3Var = this.c;
        if (mf3Var != null) {
            mf3Var.release();
        }
        try {
            ncg.d();
        } catch (o55 e) {
            throw new laf(e);
        }
    }
}
