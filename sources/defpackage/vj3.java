package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class vj3 implements qme {
    public final kke a;
    public final lke b;
    public final qke c;
    public final ArrayDeque d;
    public final ns4 e;
    public Surface f;
    public cx4 g;
    public long h;
    public nme i;
    public Executor j;
    public zje k;

    public vj3(kke kkeVar, lke lkeVar, y0c y0cVar) {
        this.a = kkeVar;
        this.b = lkeVar;
        kkeVar.k = y0cVar;
        ns4 ns4Var = new ns4(new oq2(kkeVar, (byte) 22));
        this.e = ns4Var;
        this.c = new qke(new sa7(this), kkeVar, lkeVar, ns4Var);
        this.d = new ArrayDeque();
        this.g = new cx4(new bx4());
        this.h = -9223372036854775807L;
        this.i = nme.F;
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
        qke qkeVar = this.c;
        long j = qkeVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            qkeVar.i = Long.MIN_VALUE;
            qkeVar.j = Long.MIN_VALUE;
        }
        qkeVar.k = j;
    }

    @Override
    public final boolean c() {
        qke qkeVar = this.c;
        long j = qkeVar.k;
        if (j != -9223372036854775807L && qkeVar.j == j) {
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
    public final void f(Surface surface, w5b w5bVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, ome omeVar) {
        this.d.add(omeVar);
        qke qkeVar = this.c;
        qkeVar.f.b(j);
        qkeVar.i = j;
        qkeVar.k = -9223372036854775807L;
        this.j.execute(new bg3(this, (byte) 5));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        kke kkeVar = this.a;
        kkeVar.d = false;
        kkeVar.h = -9223372036854775807L;
        pke pkeVar = kkeVar.b;
        pkeVar.d = false;
        mke mkeVar = pkeVar.c;
        if (mkeVar != null) {
            mkeVar.b();
        }
        pkeVar.a();
    }

    @Override
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void j(bl3 bl3Var) {
        this.i = bl3Var;
        this.j = cv3.a;
    }

    @Override
    public final void k(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void l(int i) {
        pke pkeVar = this.a.b;
        if (pkeVar.i == i) {
            return;
        }
        pkeVar.i = i;
        pkeVar.c(true);
    }

    @Override
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean n(cx4 cx4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            kke kkeVar = this.a;
            kkeVar.b.b();
            kkeVar.f = -9223372036854775807L;
            kkeVar.e = Math.min(kkeVar.e, 1);
            kkeVar.h = -9223372036854775807L;
            kkeVar.m = false;
        }
        this.b.b();
        qke qkeVar = this.c;
        hs hsVar = qkeVar.d;
        m25 m25Var = qkeVar.f;
        m25Var.a = 0;
        m25Var.b = -1;
        m25Var.c = 0;
        qkeVar.i = -9223372036854775807L;
        qkeVar.j = -9223372036854775807L;
        qkeVar.k = -9223372036854775807L;
        hs hsVar2 = qkeVar.e;
        if (hsVar2.u() > 0) {
            if (hsVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i4h.f(z2);
            while (hsVar2.u() > 1) {
                hsVar2.m();
            }
            Object m = hsVar2.m();
            m.getClass();
            qkeVar.m = ((Long) m).longValue();
        }
        if (hsVar.u() > 0) {
            if (hsVar.u() > 0) {
                z3 = true;
            }
            i4h.f(z3);
            while (hsVar.u() > 1) {
                hsVar.m();
            }
            Object m2 = hsVar.m();
            m2.getClass();
            hsVar.b(0L, (rme) m2);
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
        } catch (cd4 e) {
            throw new pme(e, this.g);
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
    public final void t(zje zjeVar) {
        this.k = zjeVar;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, cx4 cx4Var, List list) {
        long j2;
        long j3;
        i4h.q(list.isEmpty());
        int i2 = cx4Var.A;
        int i3 = cx4Var.B;
        cx4 cx4Var2 = this.g;
        int i4 = cx4Var2.A;
        qke qkeVar = this.c;
        if (i2 != i4 || i3 != cx4Var2.B) {
            hs hsVar = qkeVar.d;
            long j4 = qkeVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            hsVar.b(j2, new rme(i2, i3));
        }
        float f = cx4Var.F;
        if (f != this.g.F) {
            ns4 ns4Var = this.e;
            ns4Var.f = f;
            ns4Var.a.c();
            ns4Var.b.c();
            ns4Var.c = false;
            ns4Var.d = -9223372036854775807L;
            ns4Var.e = 0;
            ns4Var.c();
        }
        this.g = cx4Var;
        if (j != this.h) {
            if (qkeVar.f.c == 0) {
                qkeVar.b.e(i);
                qkeVar.m = j;
            } else {
                hs hsVar2 = qkeVar.e;
                long j5 = qkeVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                hsVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void w() {
        kke kkeVar = this.a;
        if (kkeVar.e == 0) {
            kkeVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
