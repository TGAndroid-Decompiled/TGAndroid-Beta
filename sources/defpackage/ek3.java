package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class ek3 implements k3d {
    public final f1d a;
    public final g1d b;
    public final l1d c;
    public final ArrayDeque d;
    public final vs4 e;
    public Surface f;
    public ix4 g;
    public long h;
    public h3d i;
    public Executor j;
    public u0d k;

    public ek3(f1d f1dVar, g1d g1dVar, f1c f1cVar) {
        this.a = f1dVar;
        this.b = g1dVar;
        f1dVar.k = f1cVar;
        vs4 vs4Var = new vs4(new wq2(f1dVar, (byte) 22));
        this.e = vs4Var;
        this.c = new l1d(new ab7(this), f1dVar, g1dVar, vs4Var);
        this.d = new ArrayDeque();
        this.g = new ix4(new hx4());
        this.h = -9223372036854775807L;
        this.i = h3d.F;
        this.j = new oc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void b() {
        l1d l1dVar = this.c;
        long j = l1dVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            l1dVar.i = Long.MIN_VALUE;
            l1dVar.j = Long.MIN_VALUE;
        }
        l1dVar.k = j;
    }

    @Override
    public final boolean c() {
        l1d l1dVar = this.c;
        long j = l1dVar.k;
        if (j != -9223372036854775807L && l1dVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f(Surface surface, d6b d6bVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, i3d i3dVar) {
        this.d.add(i3dVar);
        l1d l1dVar = this.c;
        l1dVar.f.b(j);
        l1dVar.i = j;
        l1dVar.k = -9223372036854775807L;
        this.j.execute(new kg3(this, (byte) 4));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        f1d f1dVar = this.a;
        f1dVar.d = false;
        f1dVar.h = -9223372036854775807L;
        k1d k1dVar = f1dVar.b;
        k1dVar.d = false;
        h1d h1dVar = k1dVar.c;
        if (h1dVar != null) {
            h1dVar.b();
        }
        k1dVar.a();
    }

    @Override
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void j(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void k(int i) {
        k1d k1dVar = this.a.b;
        if (k1dVar.i == i) {
            return;
        }
        k1dVar.i = i;
        k1dVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(ix4 ix4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            f1d f1dVar = this.a;
            f1dVar.b.b();
            f1dVar.f = -9223372036854775807L;
            f1dVar.e = Math.min(f1dVar.e, 1);
            f1dVar.h = -9223372036854775807L;
            f1dVar.m = false;
        }
        this.b.b();
        l1d l1dVar = this.c;
        js jsVar = l1dVar.d;
        s25 s25Var = l1dVar.f;
        s25Var.a = 0;
        s25Var.b = -1;
        s25Var.c = 0;
        l1dVar.i = -9223372036854775807L;
        l1dVar.j = -9223372036854775807L;
        l1dVar.k = -9223372036854775807L;
        js jsVar2 = l1dVar.e;
        if (jsVar2.u() > 0) {
            if (jsVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            alf.f(z2);
            while (jsVar2.u() > 1) {
                jsVar2.m();
            }
            Object m = jsVar2.m();
            m.getClass();
            l1dVar.m = ((Long) m).longValue();
        }
        if (jsVar.u() > 0) {
            if (jsVar.u() > 0) {
                z3 = true;
            }
            alf.f(z3);
            while (jsVar.u() > 1) {
                jsVar.m();
            }
            Object m2 = jsVar.m();
            m2.getClass();
            jsVar.b(0L, (l3d) m2);
        }
        this.d.clear();
    }

    @Override
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (jd4 e) {
            throw new j3d(e, this.g);
        }
    }

    @Override
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void s(u0d u0dVar) {
        this.k = u0dVar;
    }

    @Override
    public final void t(ei3 ei3Var) {
        this.i = ei3Var;
        this.j = iv3.a;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, ix4 ix4Var, List list) {
        long j2;
        long j3;
        alf.q(list.isEmpty());
        int i2 = ix4Var.A;
        int i3 = ix4Var.B;
        ix4 ix4Var2 = this.g;
        int i4 = ix4Var2.A;
        l1d l1dVar = this.c;
        if (i2 != i4 || i3 != ix4Var2.B) {
            js jsVar = l1dVar.d;
            long j4 = l1dVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            jsVar.b(j2, new l3d(i2, i3));
        }
        float f = ix4Var.F;
        if (f != this.g.F) {
            vs4 vs4Var = this.e;
            vs4Var.f = f;
            vs4Var.a.c();
            vs4Var.b.c();
            vs4Var.c = false;
            vs4Var.d = -9223372036854775807L;
            vs4Var.e = 0;
            vs4Var.c();
        }
        this.g = ix4Var;
        if (j != this.h) {
            if (l1dVar.f.c == 0) {
                l1dVar.b.e(i);
                l1dVar.m = j;
            } else {
                js jsVar2 = l1dVar.e;
                long j5 = l1dVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                jsVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void w() {
        f1d f1dVar = this.a;
        if (f1dVar.e == 0) {
            f1dVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
