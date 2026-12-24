package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;
public final class ue3 implements t95 {
    public final Context a;
    public final te3 b;
    public qi3 c;
    public final tq2 d;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public r95 e = new vrf((byte) 17);
    public s95 f = new wuf((byte) 17);
    public q95 g = new gs2((byte) 20);
    public Executor h = iv3.a;

    public ue3(Context context, te3 te3Var, tq2 tq2Var) {
        this.a = context;
        this.b = te3Var;
        this.d = tq2Var;
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = q2e.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            ime.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            k39 h = k39.h(this.j, this.k);
            int b = v06.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            int i3 = 0;
            objArr[0] = h;
            zq9 o = b16.o(1, objArr);
            zq9 zq9Var = zq9.e;
            tq2 tq2Var = this.d;
            if (tq2Var.c == 1) {
                i3 = 2;
            }
            this.c = qi3.j(this.a, o, zq9Var, tq2Var, i3);
        }
    }

    @Override
    public final void b() {
        this.f.m();
    }

    @Override
    public final void c(n95 n95Var, u95 u95Var, long j) {
        try {
            a(u95Var.c, u95Var.d);
            this.c.getClass();
            throw null;
        } catch (v0d | w95 e) {
            this.h.execute(new ij2(this, e, j, (byte) 20));
        }
    }

    @Override
    public final void d(u95 u95Var) {
        this.e.Z(u95Var);
        this.e.J();
    }

    @Override
    public final void e(Executor executor, sj3 sj3Var) {
        this.g = sj3Var;
        this.h = executor;
    }

    @Override
    public final void f(bb7 bb7Var) {
        this.f = bb7Var;
    }

    @Override
    public final void flush() {
        qi3 qi3Var = this.c;
        if (qi3Var != null) {
            qi3Var.flush();
        }
        this.e.U0();
        this.e.J();
    }

    @Override
    public final void g(r95 r95Var) {
        this.e = r95Var;
        r95Var.J();
    }

    @Override
    public final void release() {
        qi3 qi3Var = this.c;
        if (qi3Var != null) {
            qi3Var.release();
        }
        try {
            q2e.d();
        } catch (w95 e) {
            throw new v0d(e);
        }
    }
}
