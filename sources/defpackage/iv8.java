package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class iv8 implements a1d {
    public final int a;
    public uz5 b;
    public ew4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public x0d h;
    public Executor i;
    public boolean j;
    public final lv8 k;

    public iv8(lv8 lv8Var, Context context) {
        int i;
        this.k = lv8Var;
        if (ovc.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        xu4 xu4Var = uz5.b;
        this.b = hp9.e;
        this.f = -9223372036854775807L;
        this.h = x0d.F;
        this.i = lv8.B;
    }

    @Override
    public final Surface a() {
        nif.q(this.j);
        dzc dzcVar = this.k.p;
        dzcVar.getClass();
        return dzcVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        lv8 lv8Var = this.k;
        lv8Var.x = j;
        if (lv8Var.w >= j) {
            lv8Var.e.b();
            lv8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            lv8 lv8Var = this.k;
            if (lv8Var.u == 0 && lv8Var.y && lv8Var.e.c()) {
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
        lv8 lv8Var = this.k;
        long j = lv8Var.w;
        lv8Var.b(false);
        dzc dzcVar = lv8Var.p;
        dzcVar.getClass();
        dzcVar.d();
        lv8Var.w = j;
    }

    @Override
    public final void e(float f) {
        lv8 lv8Var = this.k;
        lv8Var.j.c(f);
        lv8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, h4b h4bVar) {
        lv8 lv8Var = this.k;
        Pair pair = lv8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((h4b) lv8Var.t.second).equals(h4bVar)) {
            return;
        }
        lv8Var.t = Pair.create(surface, h4bVar);
        lv8Var.d(surface, h4bVar.a, h4bVar.b);
    }

    @Override
    public final boolean g(long j, y0d y0dVar) {
        long j2;
        long j3;
        int i;
        nif.q(this.j);
        long j4 = j + this.e;
        lv8 lv8Var = this.k;
        vyc vycVar = lv8Var.j;
        if (vycVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * vycVar.c) + vycVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = lv8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((oz6) y0dVar).b();
                return true;
            }
        }
        int i2 = lv8Var.z;
        if (i2 != -1 && i2 == lv8Var.A) {
            dzc dzcVar = lv8Var.p;
            dzcVar.getClass();
            if (dzcVar.g(0) < this.a) {
                dzc dzcVar2 = lv8Var.p;
                dzcVar2.getClass();
                if (dzcVar2.f(0)) {
                    this.f = j4;
                    ((oz6) y0dVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.h();
        }
    }

    @Override
    public final void i() {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.i();
        }
    }

    @Override
    public final void j(long j) {
        this.e = j;
    }

    @Override
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override
    public final void l() {
        h4b h4bVar = h4b.c;
        int i = h4bVar.a;
        int i2 = h4bVar.b;
        lv8 lv8Var = this.k;
        lv8Var.d(null, i, i2);
        lv8Var.t = null;
    }

    @Override
    public final boolean m(defpackage.ew4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv8.m(ew4):boolean");
    }

    @Override
    public final void n(boolean z) {
        boolean z2 = this.j;
        lv8 lv8Var = this.k;
        if (z2) {
            dzc dzcVar = lv8Var.p;
            dzcVar.getClass();
            dzcVar.flush();
        }
        this.f = -9223372036854775807L;
        lv8Var.b(z);
    }

    @Override
    public final void o(List list) {
        if (!this.b.equals(list)) {
            this.b = uz5.q(list);
            ew4 ew4Var = this.c;
            if (ew4Var != null) {
                x(ew4Var);
            }
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override
    public final void q(boolean z) {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        lv8 lv8Var = this.k;
        zi3 zi3Var = lv8Var.e;
        if (z2 && lv8Var.u == 0) {
            z3 = true;
        }
        return zi3Var.a.b(z3);
    }

    @Override
    public final void release() {
        lv8 lv8Var = this.k;
        if (lv8Var.v == 2) {
            return;
        }
        fzb fzbVar = lv8Var.o;
        if (fzbVar != null) {
            fzbVar.h();
        }
        dzc dzcVar = lv8Var.p;
        if (dzcVar != null) {
            dzcVar.release();
        }
        lv8Var.t = null;
        lv8Var.v = (byte) 2;
    }

    @Override
    public final void s(jyc jycVar) {
        lv8 lv8Var = this.k;
        lv8Var.q = jycVar;
        lv8Var.e.k = jycVar;
    }

    @Override
    public final void t(ah3 ah3Var) {
        this.h = ah3Var;
        this.i = bu3.a;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, ew4 ew4Var, List list) {
        long j2;
        nif.q(this.j);
        this.b = uz5.q(list);
        boolean z = true;
        this.d = true;
        this.c = ew4Var;
        lv8 lv8Var = this.k;
        lv8Var.x = -9223372036854775807L;
        lv8Var.y = false;
        x(ew4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!lv8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        lv8Var.k.b(j4, new kv8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        lv8 lv8Var = this.k;
        zi3 zi3Var = lv8Var.e;
        if (lv8Var.k.u() == 0) {
            zi3Var.w();
            return;
        }
        jr jrVar = new jr();
        boolean z = true;
        while (lv8Var.k.u() > 0) {
            kv8 kv8Var = (kv8) lv8Var.k.m();
            kv8Var.getClass();
            if (z) {
                int i = kv8Var.b;
                if (i != 0 && i != 1) {
                    zi3Var.w();
                } else {
                    kv8Var = new kv8(kv8Var.a, 0, kv8Var.c);
                }
                z = false;
            }
            jrVar.b(kv8Var.c, kv8Var);
        }
        lv8Var.k = jrVar;
    }

    public final void x(ew4 ew4Var) {
        dw4 a = ew4Var.a();
        rp2 rp2Var = ew4Var.L;
        if (rp2Var == null || !rp2Var.f()) {
            rp2Var = rp2.h;
        }
        a.K = rp2Var;
        ew4 ew4Var2 = new ew4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        dzc dzcVar = this.k.p;
        dzcVar.getClass();
        dzcVar.l(0, i2, ew4Var2, this.b, 0L);
    }
}
