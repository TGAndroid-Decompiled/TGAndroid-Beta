package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class lg3 implements hqc {
    public final woc a;
    public final xoc b;
    public final cpc c;
    public final ArrayDeque d;
    public final un4 e;
    public Surface f;
    public fs4 g;
    public long h;
    public fqc i;
    public Executor j;
    public uoc k;

    public lg3(woc wocVar, xoc xocVar, pqb pqbVar) {
        this.a = wocVar;
        this.b = xocVar;
        wocVar.k = pqbVar;
        un4 un4Var = new un4(new ow2(wocVar, (byte) 20));
        this.e = un4Var;
        this.c = new cpc(new vj2(this), wocVar, xocVar, un4Var);
        this.d = new ArrayDeque();
        this.g = new fs4(new es4());
        this.h = -9223372036854775807L;
        this.i = fqc.C;
        this.j = new tc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        cpc cpcVar = this.c;
        long j = cpcVar.k;
        if (j != -9223372036854775807L && cpcVar.j == j) {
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
    public final void d(Surface surface, fwa fwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void e() {
        this.b.b();
        woc wocVar = this.a;
        wocVar.d = false;
        wocVar.h = -9223372036854775807L;
        bpc bpcVar = wocVar.b;
        bpcVar.d = false;
        yoc yocVar = bpcVar.c;
        if (yocVar != null) {
            yocVar.b();
        }
        bpcVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(fs4 fs4Var, long j, int i, List list) {
        long j2;
        long j3;
        a7f.p(list.isEmpty());
        int i2 = fs4Var.A;
        int i3 = fs4Var.B;
        fs4 fs4Var2 = this.g;
        int i4 = fs4Var2.A;
        cpc cpcVar = this.c;
        if (i2 != i4 || i3 != fs4Var2.B) {
            ir irVar = cpcVar.d;
            long j4 = cpcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            irVar.b(j2, new iqc(i2, i3));
        }
        float f = fs4Var.F;
        if (f != this.g.F) {
            un4 un4Var = this.e;
            un4Var.f = f;
            un4Var.a.c();
            un4Var.b.c();
            un4Var.c = false;
            un4Var.d = -9223372036854775807L;
            un4Var.e = 0;
            un4Var.c();
        }
        this.g = fs4Var;
        if (j != this.h) {
            if (cpcVar.f.c == 0) {
                cpcVar.b.e(i);
                cpcVar.m = j;
            } else {
                ir irVar2 = cpcVar.e;
                long j5 = cpcVar.i;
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
        cpc cpcVar = this.c;
        long j = cpcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            cpcVar.i = Long.MIN_VALUE;
            cpcVar.j = Long.MIN_VALUE;
        }
        cpcVar.k = j;
    }

    @Override
    public final void j(int i) {
        bpc bpcVar = this.a.b;
        if (bpcVar.i == i) {
            return;
        }
        bpcVar.i = i;
        bpcVar.c(true);
    }

    @Override
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean l(long j, ot6 ot6Var) {
        this.d.add(ot6Var);
        cpc cpcVar = this.c;
        gx4 gx4Var = cpcVar.f;
        int i = gx4Var.c;
        long[] jArr = (long[]) gx4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = gx4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) gx4Var.e, 0, r5, i3, i2);
                gx4Var.a = 0;
                int i4 = gx4Var.c;
                gx4Var.b = i4 - 1;
                gx4Var.e = r5;
                gx4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                irb.a();
                return false;
            }
        }
        int i5 = (gx4Var.b + 1) & gx4Var.d;
        gx4Var.b = i5;
        jArr[i5] = j;
        gx4Var.c = i + 1;
        cpcVar.i = j;
        cpcVar.k = -9223372036854775807L;
        this.j.execute(new xf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean m(fs4 fs4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            woc wocVar = this.a;
            wocVar.b.b();
            wocVar.f = -9223372036854775807L;
            wocVar.e = Math.min(wocVar.e, 1);
            wocVar.h = -9223372036854775807L;
            wocVar.m = false;
        }
        this.b.b();
        cpc cpcVar = this.c;
        ir irVar = cpcVar.d;
        gx4 gx4Var = cpcVar.f;
        gx4Var.a = 0;
        gx4Var.b = -1;
        gx4Var.c = 0;
        cpcVar.i = -9223372036854775807L;
        cpcVar.j = -9223372036854775807L;
        cpcVar.k = -9223372036854775807L;
        ir irVar2 = cpcVar.e;
        if (irVar2.s() > 0) {
            if (irVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            a7f.f(z2);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            cpcVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            if (irVar.s() > 0) {
                z3 = true;
            }
            a7f.f(z3);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (iqc) l2);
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
        } catch (a94 e) {
            throw new gqc(e, this.g);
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
    public final void s(uoc uocVar) {
        this.k = uocVar;
    }

    @Override
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.i = pd3Var;
        this.j = jr3.a;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        woc wocVar = this.a;
        if (wocVar.e == 0) {
            wocVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
