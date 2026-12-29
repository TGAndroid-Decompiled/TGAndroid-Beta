package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class bh3 implements zgf {
    public final ref a;
    public final sef b;
    public final xef c;
    public final ArrayDeque d;
    public final so4 e;
    public Surface f;
    public et4 g;
    public long h;
    public wgf i;
    public Executor j;
    public gef k;

    public bh3(ref refVar, sef sefVar, irb irbVar) {
        this.a = refVar;
        this.b = sefVar;
        refVar.k = irbVar;
        so4 so4Var = new so4(new ao2(refVar, (byte) 22));
        this.e = so4Var;
        this.c = new xef(new gj2(this), refVar, sefVar, so4Var);
        this.d = new ArrayDeque();
        this.g = new et4(new dt4());
        this.h = -9223372036854775807L;
        this.i = wgf.F;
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
        xef xefVar = this.c;
        long j = xefVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            xefVar.i = Long.MIN_VALUE;
            xefVar.j = Long.MIN_VALUE;
        }
        xefVar.k = j;
    }

    @Override
    public final boolean c() {
        xef xefVar = this.c;
        long j = xefVar.k;
        if (j != -9223372036854775807L && xefVar.j == j) {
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
    public final void f(Surface surface, pwa pwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, xgf xgfVar) {
        this.d.add(xgfVar);
        xef xefVar = this.c;
        xefVar.f.b(j);
        xefVar.i = j;
        xefVar.k = -9223372036854775807L;
        this.j.execute(new fd3(this, (byte) 5));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        ref refVar = this.a;
        refVar.d = false;
        refVar.h = -9223372036854775807L;
        wef wefVar = refVar.b;
        wefVar.d = false;
        tef tefVar = wefVar.c;
        if (tefVar != null) {
            tefVar.b();
        }
        wefVar.a();
    }

    @Override
    public final void i(nk4 nk4Var) {
        this.i = nk4Var;
        this.j = cs3.a;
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
        wef wefVar = this.a.b;
        if (wefVar.i == i) {
            return;
        }
        wefVar.i = i;
        wefVar.c(true);
    }

    @Override
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean n(et4 et4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            ref refVar = this.a;
            refVar.b.b();
            refVar.f = -9223372036854775807L;
            refVar.e = Math.min(refVar.e, 1);
            refVar.h = -9223372036854775807L;
            refVar.m = false;
        }
        this.b.b();
        xef xefVar = this.c;
        ur urVar = xefVar.d;
        ny4 ny4Var = xefVar.f;
        ny4Var.a = 0;
        ny4Var.b = -1;
        ny4Var.c = 0;
        xefVar.i = -9223372036854775807L;
        xefVar.j = -9223372036854775807L;
        xefVar.k = -9223372036854775807L;
        ur urVar2 = xefVar.e;
        if (urVar2.u() > 0) {
            if (urVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wyh.f(z2);
            while (urVar2.u() > 1) {
                urVar2.m();
            }
            Object m = urVar2.m();
            m.getClass();
            xefVar.m = ((Long) m).longValue();
        }
        if (urVar.u() > 0) {
            if (urVar.u() > 0) {
                z3 = true;
            }
            wyh.f(z3);
            while (urVar.u() > 1) {
                urVar.m();
            }
            Object m2 = urVar.m();
            m2.getClass();
            urVar.b(0L, (ahf) m2);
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
        } catch (o94 e) {
            throw new ygf(e, this.g);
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
    public final void t(gef gefVar) {
        this.k = gefVar;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, et4 et4Var, List list) {
        long j2;
        long j3;
        wyh.q(list.isEmpty());
        int i2 = et4Var.A;
        int i3 = et4Var.B;
        et4 et4Var2 = this.g;
        int i4 = et4Var2.A;
        xef xefVar = this.c;
        if (i2 != i4 || i3 != et4Var2.B) {
            ur urVar = xefVar.d;
            long j4 = xefVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            urVar.b(j2, new ahf(i2, i3));
        }
        float f = et4Var.F;
        if (f != this.g.F) {
            so4 so4Var = this.e;
            so4Var.f = f;
            so4Var.a.c();
            so4Var.b.c();
            so4Var.c = false;
            so4Var.d = -9223372036854775807L;
            so4Var.e = 0;
            so4Var.c();
        }
        this.g = et4Var;
        if (j != this.h) {
            if (xefVar.f.c == 0) {
                xefVar.b.e(i);
                xefVar.m = j;
            } else {
                ur urVar2 = xefVar.e;
                long j5 = xefVar.i;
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
        ref refVar = this.a;
        if (refVar.e == 0) {
            refVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
