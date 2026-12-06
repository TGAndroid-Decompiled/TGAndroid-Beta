package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class vf3 implements eoc {
    public final rmc a;
    public final smc b;
    public final xmc c;
    public final ArrayDeque d;
    public final dn4 e;
    public Surface f;
    public or4 g;
    public long h;
    public coc i;
    public Executor j;
    public pmc k;

    public vf3(rmc rmcVar, smc smcVar, mob mobVar) {
        this.a = rmcVar;
        this.b = smcVar;
        rmcVar.k = mobVar;
        dn4 dn4Var = new dn4(new yv2(rmcVar, (byte) 20));
        this.e = dn4Var;
        this.c = new xmc(new fj2(this), rmcVar, smcVar, dn4Var);
        this.d = new ArrayDeque();
        this.g = new or4(new nr4());
        this.h = -9223372036854775807L;
        this.i = coc.C;
        this.j = new sc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        xmc xmcVar = this.c;
        long j = xmcVar.k;
        if (j != -9223372036854775807L && xmcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void c(Surface surface, gua guaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void d(float f) {
        this.a.g(f);
    }

    @Override
    public final void e() {
        this.b.b();
        rmc rmcVar = this.a;
        rmcVar.d = false;
        rmcVar.h = -9223372036854775807L;
        wmc wmcVar = rmcVar.b;
        wmcVar.d = false;
        tmc tmcVar = wmcVar.c;
        if (tmcVar != null) {
            tmcVar.b();
        }
        wmcVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(or4 or4Var, long j, int i, List list) {
        long j2;
        long j3;
        u4f.p(list.isEmpty());
        int i2 = or4Var.A;
        int i3 = or4Var.B;
        or4 or4Var2 = this.g;
        int i4 = or4Var2.A;
        xmc xmcVar = this.c;
        if (i2 != i4 || i3 != or4Var2.B) {
            ar arVar = xmcVar.d;
            long j4 = xmcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            arVar.b(j2, new foc(i2, i3));
        }
        float f = or4Var.F;
        if (f != this.g.F) {
            dn4 dn4Var = this.e;
            dn4Var.f = f;
            dn4Var.a.c();
            dn4Var.b.c();
            dn4Var.c = false;
            dn4Var.d = -9223372036854775807L;
            dn4Var.e = 0;
            dn4Var.c();
        }
        this.g = or4Var;
        if (j != this.h) {
            if (xmcVar.f.c == 0) {
                xmcVar.b.e(i);
                xmcVar.m = j;
            } else {
                ar arVar2 = xmcVar.e;
                long j5 = xmcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                arVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void i() {
        xmc xmcVar = this.c;
        long j = xmcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            xmcVar.i = Long.MIN_VALUE;
            xmcVar.j = Long.MIN_VALUE;
        }
        xmcVar.k = j;
    }

    @Override
    public final void j(int i) {
        wmc wmcVar = this.a.b;
        if (wmcVar.i == i) {
            return;
        }
        wmcVar.i = i;
        wmcVar.c(true);
    }

    @Override
    public final void k(ad3 ad3Var) {
        this.i = ad3Var;
        this.j = tq3.a;
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, pr6 pr6Var) {
        this.d.add(pr6Var);
        xmc xmcVar = this.c;
        qw4 qw4Var = xmcVar.f;
        int i = qw4Var.c;
        long[] jArr = (long[]) qw4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = qw4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) qw4Var.e, 0, r5, i3, i2);
                qw4Var.a = 0;
                int i4 = qw4Var.c;
                qw4Var.b = i4 - 1;
                qw4Var.e = r5;
                qw4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                fpb.b();
                return false;
            }
        }
        int i5 = (qw4Var.b + 1) & qw4Var.d;
        qw4Var.b = i5;
        jArr[i5] = j;
        qw4Var.c = i + 1;
        xmcVar.i = j;
        xmcVar.k = -9223372036854775807L;
        this.j.execute(new hf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean n(or4 or4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            rmc rmcVar = this.a;
            rmcVar.b.b();
            rmcVar.f = -9223372036854775807L;
            rmcVar.e = Math.min(rmcVar.e, 1);
            rmcVar.h = -9223372036854775807L;
            rmcVar.m = false;
        }
        this.b.b();
        xmc xmcVar = this.c;
        ar arVar = xmcVar.d;
        qw4 qw4Var = xmcVar.f;
        qw4Var.a = 0;
        qw4Var.b = -1;
        qw4Var.c = 0;
        xmcVar.i = -9223372036854775807L;
        xmcVar.j = -9223372036854775807L;
        xmcVar.k = -9223372036854775807L;
        ar arVar2 = xmcVar.e;
        if (arVar2.s() > 0) {
            if (arVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            u4f.f(z2);
            while (arVar2.s() > 1) {
                arVar2.l();
            }
            Object l = arVar2.l();
            l.getClass();
            xmcVar.m = ((Long) l).longValue();
        }
        if (arVar.s() > 0) {
            if (arVar.s() > 0) {
                z3 = true;
            }
            u4f.f(z3);
            while (arVar.s() > 1) {
                arVar.l();
            }
            Object l2 = arVar.l();
            l2.getClass();
            arVar.b(0L, (foc) l2);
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
        } catch (j84 e) {
            throw new doc(e, this.g);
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
    public final void t(pmc pmcVar) {
        this.k = pmcVar;
    }

    @Override
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        rmc rmcVar = this.a;
        if (rmcVar.e == 0) {
            rmcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
