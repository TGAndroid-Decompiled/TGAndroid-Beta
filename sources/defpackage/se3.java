package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;
public final class se3 implements r95 {
    public final Context a;
    public final re3 b;
    public oi3 c;
    public final rq2 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public p95 e = new mqf((byte) 17);
    public q95 f = new ntf((byte) 17);
    public o95 g = new es2((byte) 20);
    public Executor h = gv3.a;

    public se3(Context context, re3 re3Var, rq2 rq2Var) {
        this.a = context;
        this.b = re3Var;
        this.d = rq2Var;
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = i1e.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            fle.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            k29 h = k29.h(this.j, this.k);
            int b = r06.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            int i3 = 0;
            objArr[0] = h;
            zp9 o = x06.o(1, objArr);
            zp9 zp9Var = zp9.e;
            rq2 rq2Var = this.d;
            if (rq2Var.c == 1) {
                i3 = 2;
            }
            this.c = oi3.j(this.a, o, zp9Var, rq2Var, i3);
        }
    }

    @Override
    public final void b() {
        this.f.m();
    }

    @Override
    public final void c(l95 l95Var, s95 s95Var, long j) {
        try {
            a(s95Var.c, s95Var.d);
            this.c.getClass();
            throw null;
        } catch (jzc | u95 e) {
            this.h.execute(new gj2(this, e, j, (byte) 20));
        }
    }

    @Override
    public final void d(s95 s95Var) {
        this.e.Y(s95Var);
        this.e.J();
    }

    @Override
    public final void e(Executor executor, qj3 qj3Var) {
        this.g = qj3Var;
        this.h = executor;
    }

    @Override
    public final void f(ma7 ma7Var) {
        this.f = ma7Var;
    }

    @Override
    public final void flush() {
        oi3 oi3Var = this.c;
        if (oi3Var != null) {
            oi3Var.flush();
        }
        this.e.T0();
        this.e.J();
    }

    @Override
    public final void g(p95 p95Var) {
        this.e = p95Var;
        p95Var.J();
    }

    @Override
    public final void release() {
        oi3 oi3Var = this.c;
        if (oi3Var != null) {
            oi3Var.release();
        }
        try {
            i1e.d();
        } catch (u95 e) {
            throw new jzc(e);
        }
    }
}
