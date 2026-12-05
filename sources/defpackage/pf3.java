package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class pf3 implements xnc {
    public final kmc a;
    public final lmc b;
    public final qmc c;
    public final ArrayDeque d;
    public final bn4 e;
    public Surface f;
    public mr4 g;
    public long h;
    public vnc i;
    public Executor j;
    public imc k;

    public pf3(kmc kmcVar, lmc lmcVar, eob eobVar) {
        this.a = kmcVar;
        this.b = lmcVar;
        kmcVar.k = eobVar;
        bn4 bn4Var = new bn4(new dv2(kmcVar, (byte) 21));
        this.e = bn4Var;
        this.c = new qmc(new aj2(this), kmcVar, lmcVar, bn4Var);
        this.d = new ArrayDeque();
        this.g = new mr4(new lr4());
        this.h = -9223372036854775807L;
        this.i = vnc.C;
        this.j = new qc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        qmc qmcVar = this.c;
        long j = qmcVar.k;
        if (j != -9223372036854775807L && qmcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(or3 or3Var) {
        this.i = or3Var;
        this.j = oq3.a;
    }

    @Override
    public final Surface c() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void d(Surface surface, tta ttaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f() {
        this.b.b();
        kmc kmcVar = this.a;
        kmcVar.d = false;
        kmcVar.h = -9223372036854775807L;
        pmc pmcVar = kmcVar.b;
        pmcVar.d = false;
        mmc mmcVar = pmcVar.c;
        if (mmcVar != null) {
            mmcVar.b();
        }
        pmcVar.a();
    }

    @Override
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void h(mr4 mr4Var, long j, int i, List list) {
        long j2;
        long j3;
        q4f.p(list.isEmpty());
        int i2 = mr4Var.A;
        int i3 = mr4Var.B;
        mr4 mr4Var2 = this.g;
        int i4 = mr4Var2.A;
        qmc qmcVar = this.c;
        if (i2 != i4 || i3 != mr4Var2.B) {
            vq vqVar = qmcVar.d;
            long j4 = qmcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            vqVar.b(j2, new ync(i2, i3));
        }
        float f = mr4Var.F;
        if (f != this.g.F) {
            bn4 bn4Var = this.e;
            bn4Var.f = f;
            bn4Var.a.c();
            bn4Var.b.c();
            bn4Var.c = false;
            bn4Var.d = -9223372036854775807L;
            bn4Var.e = 0;
            bn4Var.c();
        }
        this.g = mr4Var;
        if (j != this.h) {
            if (qmcVar.f.c == 0) {
                qmcVar.b.e(i);
                qmcVar.m = j;
            } else {
                vq vqVar2 = qmcVar.e;
                long j5 = qmcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                vqVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void j() {
        qmc qmcVar = this.c;
        long j = qmcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            qmcVar.i = Long.MIN_VALUE;
            qmcVar.j = Long.MIN_VALUE;
        }
        qmcVar.k = j;
    }

    @Override
    public final void k(int i) {
        pmc pmcVar = this.a.b;
        if (pmcVar.i == i) {
            return;
        }
        pmcVar.i = i;
        pmcVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, jr6 jr6Var) {
        this.d.add(jr6Var);
        qmc qmcVar = this.c;
        lw4 lw4Var = qmcVar.f;
        int i = lw4Var.c;
        long[] jArr = (long[]) lw4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = lw4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) lw4Var.e, 0, r5, i3, i2);
                lw4Var.a = 0;
                int i4 = lw4Var.c;
                lw4Var.b = i4 - 1;
                lw4Var.e = r5;
                lw4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                xob.b();
                return false;
            }
        }
        int i5 = (lw4Var.b + 1) & lw4Var.d;
        lw4Var.b = i5;
        jArr[i5] = j;
        lw4Var.c = i + 1;
        qmcVar.i = j;
        qmcVar.k = -9223372036854775807L;
        this.j.execute(new bf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean n(mr4 mr4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            kmc kmcVar = this.a;
            kmcVar.b.b();
            kmcVar.f = -9223372036854775807L;
            kmcVar.e = Math.min(kmcVar.e, 1);
            kmcVar.h = -9223372036854775807L;
            kmcVar.m = false;
        }
        this.b.b();
        qmc qmcVar = this.c;
        vq vqVar = qmcVar.d;
        lw4 lw4Var = qmcVar.f;
        lw4Var.a = 0;
        lw4Var.b = -1;
        lw4Var.c = 0;
        qmcVar.i = -9223372036854775807L;
        qmcVar.j = -9223372036854775807L;
        qmcVar.k = -9223372036854775807L;
        vq vqVar2 = qmcVar.e;
        if (vqVar2.s() > 0) {
            if (vqVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            q4f.f(z2);
            while (vqVar2.s() > 1) {
                vqVar2.l();
            }
            Object l = vqVar2.l();
            l.getClass();
            qmcVar.m = ((Long) l).longValue();
        }
        if (vqVar.s() > 0) {
            if (vqVar.s() > 0) {
                z3 = true;
            }
            q4f.f(z3);
            while (vqVar.s() > 1) {
                vqVar.l();
            }
            Object l2 = vqVar.l();
            l2.getClass();
            vqVar.b(0L, (ync) l2);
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
        } catch (f84 e) {
            throw new wnc(e, this.g);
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
    public final void t(imc imcVar) {
        this.k = imcVar;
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
        kmc kmcVar = this.a;
        if (kmcVar.e == 0) {
            kmcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
