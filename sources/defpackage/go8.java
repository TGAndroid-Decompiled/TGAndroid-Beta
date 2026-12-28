package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class go8 implements ddf {
    public final int a;
    public dv5 b;
    public dt4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public adf h;
    public Executor i;
    public boolean j;
    public final jo8 k;

    public go8(jo8 jo8Var, Context context) {
        int i;
        this.k = jo8Var;
        if (t7f.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        xr4 xr4Var = dv5.b;
        this.b = oh9.e;
        this.f = -9223372036854775807L;
        this.h = adf.F;
        this.i = jo8.B;
    }

    @Override
    public final Surface a() {
        evh.q(this.j);
        ebf ebfVar = this.k.p;
        ebfVar.getClass();
        return ebfVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        jo8 jo8Var = this.k;
        jo8Var.x = j;
        if (jo8Var.w >= j) {
            jo8Var.e.b();
            jo8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            jo8 jo8Var = this.k;
            if (jo8Var.u == 0 && jo8Var.y && jo8Var.e.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        if (!this.j) {
            return;
        }
        jo8 jo8Var = this.k;
        long j = jo8Var.w;
        jo8Var.b(false);
        ebf ebfVar = jo8Var.p;
        ebfVar.getClass();
        ebfVar.d();
        jo8Var.w = j;
    }

    @Override
    public final void e(float f) {
        jo8 jo8Var = this.k;
        jo8Var.j.c(f);
        jo8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, vua vuaVar) {
        jo8 jo8Var = this.k;
        Pair pair = jo8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((vua) jo8Var.t.second).equals(vuaVar)) {
            return;
        }
        jo8Var.t = Pair.create(surface, vuaVar);
        jo8Var.c(surface, vuaVar.a, vuaVar.b);
    }

    @Override
    public final boolean g(long j, bdf bdfVar) {
        long j2;
        long j3;
        int i;
        evh.q(this.j);
        long j4 = j + this.e;
        jo8 jo8Var = this.k;
        waf wafVar = jo8Var.j;
        if (wafVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * wafVar.c) + wafVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = jo8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((tt6) bdfVar).b();
                return true;
            }
        }
        int i2 = jo8Var.z;
        if (i2 != -1 && i2 == jo8Var.A) {
            ebf ebfVar = jo8Var.p;
            ebfVar.getClass();
            if (ebfVar.g(0) < this.a) {
                ebf ebfVar2 = jo8Var.p;
                ebfVar2.getClass();
                if (ebfVar2.f(0)) {
                    this.f = j4;
                    ((tt6) bdfVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.h();
        }
    }

    @Override
    public final void i(mk4 mk4Var) {
        this.h = mk4Var;
        this.i = bs3.a;
    }

    @Override
    public final void j() {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.j();
        }
    }

    @Override
    public final void k(long j) {
        this.e = j;
    }

    @Override
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override
    public final void m() {
        vua vuaVar = vua.c;
        int i = vuaVar.a;
        int i2 = vuaVar.b;
        jo8 jo8Var = this.k;
        jo8Var.c(null, i, i2);
        jo8Var.t = null;
    }

    @Override
    public final boolean n(defpackage.dt4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go8.n(dt4):boolean");
    }

    @Override
    public final void o(boolean z) {
        boolean z2 = this.j;
        jo8 jo8Var = this.k;
        if (z2) {
            ebf ebfVar = jo8Var.p;
            ebfVar.getClass();
            ebfVar.flush();
        }
        this.f = -9223372036854775807L;
        jo8Var.b(z);
    }

    @Override
    public final void p(List list) {
        if (!this.b.equals(list)) {
            this.b = dv5.q(list);
            dt4 dt4Var = this.c;
            if (dt4Var != null) {
                x(dt4Var);
            }
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override
    public final void r(boolean z) {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        jo8 jo8Var = this.k;
        if (jo8Var.v == 2) {
            return;
        }
        cpb cpbVar = jo8Var.o;
        if (cpbVar != null) {
            cpbVar.h();
        }
        ebf ebfVar = jo8Var.p;
        if (ebfVar != null) {
            ebfVar.release();
        }
        jo8Var.t = null;
        jo8Var.v = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        jo8 jo8Var = this.k;
        ah3 ah3Var = jo8Var.e;
        if (z2 && jo8Var.u == 0) {
            z3 = true;
        }
        return ah3Var.a.b(z3);
    }

    @Override
    public final void t(kaf kafVar) {
        jo8 jo8Var = this.k;
        jo8Var.q = kafVar;
        jo8Var.e.k = kafVar;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, dt4 dt4Var, List list) {
        long j2;
        evh.q(this.j);
        this.b = dv5.q(list);
        boolean z = true;
        this.d = true;
        this.c = dt4Var;
        jo8 jo8Var = this.k;
        jo8Var.x = -9223372036854775807L;
        jo8Var.y = false;
        x(dt4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!jo8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        jo8Var.k.b(j4, new io8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        jo8 jo8Var = this.k;
        ah3 ah3Var = jo8Var.e;
        if (jo8Var.k.u() == 0) {
            ah3Var.w();
            return;
        }
        ur urVar = new ur();
        boolean z = true;
        while (jo8Var.k.u() > 0) {
            io8 io8Var = (io8) jo8Var.k.m();
            io8Var.getClass();
            if (z) {
                int i = io8Var.b;
                if (i != 0 && i != 1) {
                    ah3Var.w();
                } else {
                    io8Var = new io8(io8Var.a, 0, io8Var.c);
                }
                z = false;
            }
            urVar.b(io8Var.c, io8Var);
        }
        jo8Var.k = urVar;
    }

    public final void x(dt4 dt4Var) {
        ct4 a = dt4Var.a();
        wn2 wn2Var = dt4Var.L;
        if (wn2Var == null || !wn2Var.f()) {
            wn2Var = wn2.h;
        }
        a.K = wn2Var;
        dt4 dt4Var2 = new dt4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        ebf ebfVar = this.k.p;
        ebfVar.getClass();
        ebfVar.l(0, i2, dt4Var2, this.b, 0L);
    }
}
