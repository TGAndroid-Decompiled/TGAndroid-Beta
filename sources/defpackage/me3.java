package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;
public final class me3 implements n95 {
    public final Context a;
    public final le3 b;
    public hi3 c;
    public final lq2 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public l95 e = new bbh((byte) 17);
    public m95 f = new ceh((byte) 17);
    public k95 g = new yr2((byte) 20);
    public Executor h = cv3.a;

    public me3(Context context, le3 le3Var, lq2 lq2Var) {
        this.a = context;
        this.b = le3Var;
        this.d = lq2Var;
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = ylf.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            u5g.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            g39 h = g39.h(this.j, this.k);
            int b = n06.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            int i3 = 0;
            objArr[0] = h;
            tq9 o = t06.o(1, objArr);
            tq9 tq9Var = tq9.e;
            lq2 lq2Var = this.d;
            if (lq2Var.c == 1) {
                i3 = 2;
            }
            this.c = hi3.j(this.a, o, tq9Var, lq2Var, i3);
        }
    }

    @Override
    public final void b() {
        this.f.h();
    }

    @Override
    public final void c(h95 h95Var, o95 o95Var, long j) {
        try {
            a(o95Var.c, o95Var.d);
            this.c.getClass();
            throw null;
        } catch (ake | q95 e) {
            this.h.execute(new zi2(this, e, j, (byte) 20));
        }
    }

    @Override
    public final void d(o95 o95Var) {
        this.e.M(o95Var);
        this.e.C();
    }

    @Override
    public final void e(Executor executor, jj3 jj3Var) {
        this.g = jj3Var;
        this.h = executor;
    }

    @Override
    public final void f(ta7 ta7Var) {
        this.f = ta7Var;
    }

    @Override
    public final void flush() {
        hi3 hi3Var = this.c;
        if (hi3Var != null) {
            hi3Var.flush();
        }
        this.e.N0();
        this.e.C();
    }

    @Override
    public final void g(l95 l95Var) {
        this.e = l95Var;
        l95Var.C();
    }

    @Override
    public final void release() {
        hi3 hi3Var = this.c;
        if (hi3Var != null) {
            hi3Var.release();
        }
        try {
            ylf.d();
        } catch (q95 e) {
            throw new ake(e);
        }
    }
}
