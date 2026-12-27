package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class qw8 implements qme {
    public final int a;
    public t06 b;
    public cx4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public nme h;
    public Executor i;
    public boolean j;
    public final tw8 k;

    public qw8(tw8 tw8Var, Context context) {
        int i;
        this.k = tw8Var;
        if (ghe.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        vv4 vv4Var = t06.b;
        this.b = tq9.e;
        this.f = -9223372036854775807L;
        this.h = nme.F;
        this.i = tw8.B;
    }

    @Override
    public final Surface a() {
        i4h.q(this.j);
        tke tkeVar = this.k.p;
        tkeVar.getClass();
        return tkeVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        tw8 tw8Var = this.k;
        tw8Var.x = j;
        if (tw8Var.w >= j) {
            tw8Var.e.b();
            tw8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            tw8 tw8Var = this.k;
            if (tw8Var.u == 0 && tw8Var.y && tw8Var.e.c()) {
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
        tw8 tw8Var = this.k;
        long j = tw8Var.w;
        tw8Var.b(false);
        tke tkeVar = tw8Var.p;
        tkeVar.getClass();
        tkeVar.d();
        tw8Var.w = j;
    }

    @Override
    public final void e(float f) {
        tw8 tw8Var = this.k;
        tw8Var.j.c(f);
        tw8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, w5b w5bVar) {
        tw8 tw8Var = this.k;
        Pair pair = tw8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((w5b) tw8Var.t.second).equals(w5bVar)) {
            return;
        }
        tw8Var.t = Pair.create(surface, w5bVar);
        tw8Var.d(surface, w5bVar.a, w5bVar.b);
    }

    @Override
    public final boolean g(long j, ome omeVar) {
        long j2;
        long j3;
        int i;
        i4h.q(this.j);
        long j4 = j + this.e;
        tw8 tw8Var = this.k;
        lke lkeVar = tw8Var.j;
        if (lkeVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * lkeVar.c) + lkeVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = tw8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((r07) omeVar).b();
                return true;
            }
        }
        int i2 = tw8Var.z;
        if (i2 != -1 && i2 == tw8Var.A) {
            tke tkeVar = tw8Var.p;
            tkeVar.getClass();
            if (tkeVar.g(0) < this.a) {
                tke tkeVar2 = tw8Var.p;
                tkeVar2.getClass();
                if (tkeVar2.f(0)) {
                    this.f = j4;
                    ((r07) omeVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.h();
        }
    }

    @Override
    public final void i() {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.i();
        }
    }

    @Override
    public final void j(bl3 bl3Var) {
        this.h = bl3Var;
        this.i = cv3.a;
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
        w5b w5bVar = w5b.c;
        int i = w5bVar.a;
        int i2 = w5bVar.b;
        tw8 tw8Var = this.k;
        tw8Var.d(null, i, i2);
        tw8Var.t = null;
    }

    @Override
    public final boolean n(defpackage.cx4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw8.n(cx4):boolean");
    }

    @Override
    public final void o(boolean z) {
        boolean z2 = this.j;
        tw8 tw8Var = this.k;
        if (z2) {
            tke tkeVar = tw8Var.p;
            tkeVar.getClass();
            tkeVar.flush();
        }
        this.f = -9223372036854775807L;
        tw8Var.b(z);
    }

    @Override
    public final void p(List list) {
        if (!this.b.equals(list)) {
            this.b = t06.q(list);
            cx4 cx4Var = this.c;
            if (cx4Var != null) {
                x(cx4Var);
            }
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override
    public final void r(boolean z) {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        tw8 tw8Var = this.k;
        if (tw8Var.v == 2) {
            return;
        }
        a1c a1cVar = tw8Var.o;
        if (a1cVar != null) {
            a1cVar.h();
        }
        tke tkeVar = tw8Var.p;
        if (tkeVar != null) {
            tkeVar.release();
        }
        tw8Var.t = null;
        tw8Var.v = (byte) 2;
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
        tw8 tw8Var = this.k;
        vj3 vj3Var = tw8Var.e;
        if (z2 && tw8Var.u == 0) {
            z3 = true;
        }
        return vj3Var.a.b(z3);
    }

    @Override
    public final void t(zje zjeVar) {
        tw8 tw8Var = this.k;
        tw8Var.q = zjeVar;
        tw8Var.e.k = zjeVar;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, cx4 cx4Var, List list) {
        long j2;
        i4h.q(this.j);
        this.b = t06.q(list);
        boolean z = true;
        this.d = true;
        this.c = cx4Var;
        tw8 tw8Var = this.k;
        tw8Var.x = -9223372036854775807L;
        tw8Var.y = false;
        x(cx4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!tw8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        tw8Var.k.b(j4, new sw8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        tw8 tw8Var = this.k;
        vj3 vj3Var = tw8Var.e;
        if (tw8Var.k.u() == 0) {
            vj3Var.w();
            return;
        }
        hs hsVar = new hs();
        boolean z = true;
        while (tw8Var.k.u() > 0) {
            sw8 sw8Var = (sw8) tw8Var.k.m();
            sw8Var.getClass();
            if (z) {
                int i = sw8Var.b;
                if (i != 0 && i != 1) {
                    vj3Var.w();
                } else {
                    sw8Var = new sw8(sw8Var.a, 0, sw8Var.c);
                }
                z = false;
            }
            hsVar.b(sw8Var.c, sw8Var);
        }
        tw8Var.k = hsVar;
    }

    public final void x(cx4 cx4Var) {
        bx4 a = cx4Var.a();
        lq2 lq2Var = cx4Var.L;
        if (lq2Var == null || !lq2Var.f()) {
            lq2Var = lq2.h;
        }
        a.K = lq2Var;
        cx4 cx4Var2 = new cx4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        tke tkeVar = this.k.p;
        tkeVar.getClass();
        tkeVar.l(0, i2, cx4Var2, this.b, 0L);
    }
}
