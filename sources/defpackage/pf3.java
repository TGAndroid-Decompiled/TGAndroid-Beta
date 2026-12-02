package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class pf3 implements hmc {
    public final wkc a;
    public final xkc b;
    public final clc c;
    public final ArrayDeque d;
    public final sm4 e;
    public Surface f;
    public dr4 g;
    public long h;
    public fmc i;
    public Executor j;
    public ukc k;

    public pf3(wkc wkcVar, xkc xkcVar, rmb rmbVar) {
        this.a = wkcVar;
        this.b = xkcVar;
        wkcVar.k = rmbVar;
        sm4 sm4Var = new sm4(new dv2(wkcVar, (byte) 21));
        this.e = sm4Var;
        this.c = new clc(new aj2(this), wkcVar, xkcVar, sm4Var);
        this.d = new ArrayDeque();
        this.g = new dr4(new cr4());
        this.h = -9223372036854775807L;
        this.i = fmc.C;
        this.j = new pc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        clc clcVar = this.c;
        long j = clcVar.k;
        if (j != -9223372036854775807L && clcVar.j == j) {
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
    public final void c(Surface surface, hsa hsaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void d() {
        this.b.b();
        wkc wkcVar = this.a;
        wkcVar.d = false;
        wkcVar.h = -9223372036854775807L;
        blc blcVar = wkcVar.b;
        blcVar.d = false;
        ykc ykcVar = blcVar.c;
        if (ykcVar != null) {
            ykcVar.b();
        }
        blcVar.a();
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(dr4 dr4Var, long j, int i, List list) {
        long j2;
        long j3;
        w2f.p(list.isEmpty());
        int i2 = dr4Var.A;
        int i3 = dr4Var.B;
        dr4 dr4Var2 = this.g;
        int i4 = dr4Var2.A;
        clc clcVar = this.c;
        if (i2 != i4 || i3 != dr4Var2.B) {
            uq uqVar = clcVar.d;
            long j4 = clcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            uqVar.b(j2, new imc(i2, i3));
        }
        float f = dr4Var.F;
        if (f != this.g.F) {
            sm4 sm4Var = this.e;
            sm4Var.f = f;
            sm4Var.a.c();
            sm4Var.b.c();
            sm4Var.c = false;
            sm4Var.d = -9223372036854775807L;
            sm4Var.e = 0;
            sm4Var.c();
        }
        this.g = dr4Var;
        if (j != this.h) {
            if (clcVar.f.c == 0) {
                clcVar.b.e(i);
                clcVar.m = j;
            } else {
                uq uqVar2 = clcVar.e;
                long j5 = clcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                uqVar2.b(j3, Long.valueOf(j));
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
        clc clcVar = this.c;
        long j = clcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            clcVar.i = Long.MIN_VALUE;
            clcVar.j = Long.MIN_VALUE;
        }
        clcVar.k = j;
    }

    @Override
    public final void j(int i) {
        blc blcVar = this.a.b;
        if (blcVar.i == i) {
            return;
        }
        blcVar.i = i;
        blcVar.c(true);
    }

    @Override
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean l(long j, xq6 xq6Var) {
        this.d.add(xq6Var);
        clc clcVar = this.c;
        cw4 cw4Var = clcVar.f;
        int i = cw4Var.c;
        long[] jArr = (long[]) cw4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = cw4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) cw4Var.e, 0, r5, i3, i2);
                cw4Var.a = 0;
                int i4 = cw4Var.c;
                cw4Var.b = i4 - 1;
                cw4Var.e = r5;
                cw4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                knb.c();
                return false;
            }
        }
        int i5 = (cw4Var.b + 1) & cw4Var.d;
        cw4Var.b = i5;
        jArr[i5] = j;
        cw4Var.c = i + 1;
        clcVar.i = j;
        clcVar.k = -9223372036854775807L;
        this.j.execute(new bf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean m(dr4 dr4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            wkc wkcVar = this.a;
            wkcVar.b.b();
            wkcVar.f = -9223372036854775807L;
            wkcVar.e = Math.min(wkcVar.e, 1);
            wkcVar.h = -9223372036854775807L;
            wkcVar.m = false;
        }
        this.b.b();
        clc clcVar = this.c;
        uq uqVar = clcVar.d;
        cw4 cw4Var = clcVar.f;
        cw4Var.a = 0;
        cw4Var.b = -1;
        cw4Var.c = 0;
        clcVar.i = -9223372036854775807L;
        clcVar.j = -9223372036854775807L;
        clcVar.k = -9223372036854775807L;
        uq uqVar2 = clcVar.e;
        if (uqVar2.s() > 0) {
            if (uqVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            w2f.f(z2);
            while (uqVar2.s() > 1) {
                uqVar2.l();
            }
            Object l = uqVar2.l();
            l.getClass();
            clcVar.m = ((Long) l).longValue();
        }
        if (uqVar.s() > 0) {
            if (uqVar.s() > 0) {
                z3 = true;
            }
            w2f.f(z3);
            while (uqVar.s() > 1) {
                uqVar.l();
            }
            Object l2 = uqVar.l();
            l2.getClass();
            uqVar.b(0L, (imc) l2);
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
        } catch (f84 e) {
            throw new gmc(e, this.g);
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
    public final void s(ukc ukcVar) {
        this.k = ukcVar;
    }

    @Override
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void u(nz3 nz3Var) {
        this.i = nz3Var;
        this.j = nq3.a;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        wkc wkcVar = this.a;
        if (wkcVar.e == 0) {
            wkcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
