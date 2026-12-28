package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class ah3 implements ddf {
    public final vaf a;
    public final waf b;
    public final bbf c;
    public final ArrayDeque d;
    public final ro4 e;
    public Surface f;
    public dt4 g;
    public long h;
    public adf i;
    public Executor j;
    public kaf k;

    public ah3(vaf vafVar, waf wafVar, apb apbVar) {
        this.a = vafVar;
        this.b = wafVar;
        vafVar.k = apbVar;
        ro4 ro4Var = new ro4(new zn2(vafVar, (byte) 22));
        this.e = ro4Var;
        this.c = new bbf(new fj2(this), vafVar, wafVar, ro4Var);
        this.d = new ArrayDeque();
        this.g = new dt4(new ct4());
        this.h = -9223372036854775807L;
        this.i = adf.F;
        this.j = new lc((byte) 2);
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
        bbf bbfVar = this.c;
        long j = bbfVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            bbfVar.i = Long.MIN_VALUE;
            bbfVar.j = Long.MIN_VALUE;
        }
        bbfVar.k = j;
    }

    @Override
    public final boolean c() {
        bbf bbfVar = this.c;
        long j = bbfVar.k;
        if (j != -9223372036854775807L && bbfVar.j == j) {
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
    public final void f(Surface surface, vua vuaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, bdf bdfVar) {
        this.d.add(bdfVar);
        bbf bbfVar = this.c;
        bbfVar.f.b(j);
        bbfVar.i = j;
        bbfVar.k = -9223372036854775807L;
        this.j.execute(new ed3(this, (byte) 5));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        vaf vafVar = this.a;
        vafVar.d = false;
        vafVar.h = -9223372036854775807L;
        abf abfVar = vafVar.b;
        abfVar.d = false;
        xaf xafVar = abfVar.c;
        if (xafVar != null) {
            xafVar.b();
        }
        abfVar.a();
    }

    @Override
    public final void i(mk4 mk4Var) {
        this.i = mk4Var;
        this.j = bs3.a;
    }

    @Override
    public final void j() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void k(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void l(int i) {
        abf abfVar = this.a.b;
        if (abfVar.i == i) {
            return;
        }
        abfVar.i = i;
        abfVar.c(true);
    }

    @Override
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean n(dt4 dt4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            vaf vafVar = this.a;
            vafVar.b.b();
            vafVar.f = -9223372036854775807L;
            vafVar.e = Math.min(vafVar.e, 1);
            vafVar.h = -9223372036854775807L;
            vafVar.m = false;
        }
        this.b.b();
        bbf bbfVar = this.c;
        ur urVar = bbfVar.d;
        my4 my4Var = bbfVar.f;
        my4Var.a = 0;
        my4Var.b = -1;
        my4Var.c = 0;
        bbfVar.i = -9223372036854775807L;
        bbfVar.j = -9223372036854775807L;
        bbfVar.k = -9223372036854775807L;
        ur urVar2 = bbfVar.e;
        if (urVar2.u() > 0) {
            if (urVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            evh.f(z2);
            while (urVar2.u() > 1) {
                urVar2.m();
            }
            Object m = urVar2.m();
            m.getClass();
            bbfVar.m = ((Long) m).longValue();
        }
        if (urVar.u() > 0) {
            if (urVar.u() > 0) {
                z3 = true;
            }
            evh.f(z3);
            while (urVar.u() > 1) {
                urVar.m();
            }
            Object m2 = urVar.m();
            m2.getClass();
            urVar.b(0L, (edf) m2);
        }
        this.d.clear();
    }

    @Override
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (n94 e) {
            throw new cdf(e, this.g);
        }
    }

    @Override
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void t(kaf kafVar) {
        this.k = kafVar;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, dt4 dt4Var, List list) {
        long j2;
        long j3;
        evh.q(list.isEmpty());
        int i2 = dt4Var.A;
        int i3 = dt4Var.B;
        dt4 dt4Var2 = this.g;
        int i4 = dt4Var2.A;
        bbf bbfVar = this.c;
        if (i2 != i4 || i3 != dt4Var2.B) {
            ur urVar = bbfVar.d;
            long j4 = bbfVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            urVar.b(j2, new edf(i2, i3));
        }
        float f = dt4Var.F;
        if (f != this.g.F) {
            ro4 ro4Var = this.e;
            ro4Var.f = f;
            ro4Var.a.c();
            ro4Var.b.c();
            ro4Var.c = false;
            ro4Var.d = -9223372036854775807L;
            ro4Var.e = 0;
            ro4Var.c();
        }
        this.g = dt4Var;
        if (j != this.h) {
            if (bbfVar.f.c == 0) {
                bbfVar.b.e(i);
                bbfVar.m = j;
            } else {
                ur urVar2 = bbfVar.e;
                long j5 = bbfVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                urVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void w() {
        vaf vafVar = this.a;
        if (vafVar.e == 0) {
            vafVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
