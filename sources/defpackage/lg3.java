package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class lg3 implements rqc {
    public final fpc a;
    public final gpc b;
    public final lpc c;
    public final ArrayDeque d;
    public final xn4 e;
    public Surface f;
    public is4 g;
    public long h;
    public pqc i;
    public Executor j;
    public dpc k;

    public lg3(fpc fpcVar, gpc gpcVar, arb arbVar) {
        this.a = fpcVar;
        this.b = gpcVar;
        fpcVar.k = arbVar;
        xn4 xn4Var = new xn4(new ow2(fpcVar, (byte) 20));
        this.e = xn4Var;
        this.c = new lpc(new vj2(this), fpcVar, gpcVar, xn4Var);
        this.d = new ArrayDeque();
        this.g = new is4(new hs4());
        this.h = -9223372036854775807L;
        this.i = pqc.C;
        this.j = new tc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        lpc lpcVar = this.c;
        long j = lpcVar.k;
        if (j != -9223372036854775807L && lpcVar.j == j) {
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
    public final void c(float f) {
        this.a.g(f);
    }

    @Override
    public final void d(Surface surface, jwa jwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void e() {
        this.b.b();
        fpc fpcVar = this.a;
        fpcVar.d = false;
        fpcVar.h = -9223372036854775807L;
        kpc kpcVar = fpcVar.b;
        kpcVar.d = false;
        hpc hpcVar = kpcVar.c;
        if (hpcVar != null) {
            hpcVar.b();
        }
        kpcVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(is4 is4Var, long j, int i, List list) {
        long j2;
        long j3;
        m7f.p(list.isEmpty());
        int i2 = is4Var.A;
        int i3 = is4Var.B;
        is4 is4Var2 = this.g;
        int i4 = is4Var2.A;
        lpc lpcVar = this.c;
        if (i2 != i4 || i3 != is4Var2.B) {
            ir irVar = lpcVar.d;
            long j4 = lpcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            irVar.b(j2, new sqc(i2, i3));
        }
        float f = is4Var.F;
        if (f != this.g.F) {
            xn4 xn4Var = this.e;
            xn4Var.f = f;
            xn4Var.a.c();
            xn4Var.b.c();
            xn4Var.c = false;
            xn4Var.d = -9223372036854775807L;
            xn4Var.e = 0;
            xn4Var.c();
        }
        this.g = is4Var;
        if (j != this.h) {
            if (lpcVar.f.c == 0) {
                lpcVar.b.e(i);
                lpcVar.m = j;
            } else {
                ir irVar2 = lpcVar.e;
                long j5 = lpcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                irVar2.b(j3, Long.valueOf(j));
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
        lpc lpcVar = this.c;
        long j = lpcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            lpcVar.i = Long.MIN_VALUE;
            lpcVar.j = Long.MIN_VALUE;
        }
        lpcVar.k = j;
    }

    @Override
    public final void j(int i) {
        kpc kpcVar = this.a.b;
        if (kpcVar.i == i) {
            return;
        }
        kpcVar.i = i;
        kpcVar.c(true);
    }

    @Override
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean l(long j, rt6 rt6Var) {
        this.d.add(rt6Var);
        lpc lpcVar = this.c;
        jx4 jx4Var = lpcVar.f;
        int i = jx4Var.c;
        long[] jArr = (long[]) jx4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = jx4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) jx4Var.e, 0, r5, i3, i2);
                jx4Var.a = 0;
                int i4 = jx4Var.c;
                jx4Var.b = i4 - 1;
                jx4Var.e = r5;
                jx4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                trb.a();
                return false;
            }
        }
        int i5 = (jx4Var.b + 1) & jx4Var.d;
        jx4Var.b = i5;
        jArr[i5] = j;
        jx4Var.c = i + 1;
        lpcVar.i = j;
        lpcVar.k = -9223372036854775807L;
        this.j.execute(new xf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean m(is4 is4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            fpc fpcVar = this.a;
            fpcVar.b.b();
            fpcVar.f = -9223372036854775807L;
            fpcVar.e = Math.min(fpcVar.e, 1);
            fpcVar.h = -9223372036854775807L;
            fpcVar.m = false;
        }
        this.b.b();
        lpc lpcVar = this.c;
        ir irVar = lpcVar.d;
        jx4 jx4Var = lpcVar.f;
        jx4Var.a = 0;
        jx4Var.b = -1;
        jx4Var.c = 0;
        lpcVar.i = -9223372036854775807L;
        lpcVar.j = -9223372036854775807L;
        lpcVar.k = -9223372036854775807L;
        ir irVar2 = lpcVar.e;
        if (irVar2.s() > 0) {
            if (irVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            m7f.f(z2);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            lpcVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            if (irVar.s() > 0) {
                z3 = true;
            }
            m7f.f(z3);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (sqc) l2);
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
        } catch (d94 e) {
            throw new qqc(e, this.g);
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
    public final void s(dpc dpcVar) {
        this.k = dpcVar;
    }

    @Override
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.i = pd3Var;
        this.j = mr3.a;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        fpc fpcVar = this.a;
        if (fpcVar.e == 0) {
            fpcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
