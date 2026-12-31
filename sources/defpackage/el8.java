package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class el8 implements cpf {
    public final int a;
    public vr5 b;
    public qq4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public zof h;
    public Executor i;
    public boolean j;
    public final hl8 k;

    public el8(hl8 hl8Var, Context context) {
        int i;
        this.k = hl8Var;
        if (pjf.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        mp4 mp4Var = vr5.b;
        this.b = wd9.e;
        this.f = -9223372036854775807L;
        this.h = zof.F;
        this.i = hl8.B;
    }

    @Override
    public final Surface a() {
        a7i.q(this.j);
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        return dnfVar.k(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        hl8 hl8Var = this.k;
        hl8Var.x = j;
        if (hl8Var.w >= j) {
            hl8Var.e.b();
            hl8Var.y = true;
        }
    }

    @Override
    public final void c(float f) {
        hl8 hl8Var = this.k;
        hl8Var.j.c(f);
        hl8Var.e.c(f);
    }

    @Override
    public final boolean d() {
        if (this.j) {
            hl8 hl8Var = this.k;
            if (hl8Var.u == 0 && hl8Var.y && hl8Var.e.d()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        if (!this.j) {
            return;
        }
        hl8 hl8Var = this.k;
        long j = hl8Var.w;
        hl8Var.b(false);
        dnf dnfVar = hl8Var.p;
        dnfVar.getClass();
        dnfVar.e();
        hl8Var.w = j;
    }

    @Override
    public final void f(Surface surface, ypa ypaVar) {
        hl8 hl8Var = this.k;
        Pair pair = hl8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((ypa) hl8Var.t.second).equals(ypaVar)) {
            return;
        }
        hl8Var.t = Pair.create(surface, ypaVar);
        hl8Var.c(surface, ypaVar.a, ypaVar.b);
    }

    @Override
    public final boolean g(long j, apf apfVar) {
        long j2;
        long j3;
        int i;
        a7i.q(this.j);
        long j4 = j + this.e;
        hl8 hl8Var = this.k;
        vmf vmfVar = hl8Var.j;
        if (vmfVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * vmfVar.c) + vmfVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = hl8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((dr6) apfVar).b();
                return true;
            }
        }
        int i2 = hl8Var.z;
        if (i2 != -1 && i2 == hl8Var.A) {
            dnf dnfVar = hl8Var.p;
            dnfVar.getClass();
            if (dnfVar.h(0) < this.a) {
                dnf dnfVar2 = hl8Var.p;
                dnfVar2.getClass();
                if (dnfVar2.g(0)) {
                    this.f = j4;
                    ((dr6) apfVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.h();
        }
    }

    @Override
    public final void i() {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.i();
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
        ypa ypaVar = ypa.c;
        int i = ypaVar.a;
        int i2 = ypaVar.b;
        hl8 hl8Var = this.k;
        hl8Var.c(null, i, i2);
        hl8Var.t = null;
    }

    @Override
    public final boolean m(defpackage.qq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el8.m(qq4):boolean");
    }

    @Override
    public final void n(boolean z) {
        boolean z2 = this.j;
        hl8 hl8Var = this.k;
        if (z2) {
            dnf dnfVar = hl8Var.p;
            dnfVar.getClass();
            dnfVar.flush();
        }
        this.f = -9223372036854775807L;
        hl8Var.b(z);
    }

    @Override
    public final void o(List list) {
        if (!this.b.equals(list)) {
            this.b = vr5.q(list);
            qq4 qq4Var = this.c;
            if (qq4Var != null) {
                x(qq4Var);
            }
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override
    public final void q(boolean z) {
        hl8 hl8Var = this.k;
        if (hl8Var.d) {
            hl8Var.e.q(z);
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
        hl8 hl8Var = this.k;
        kf3 kf3Var = hl8Var.e;
        if (z2 && hl8Var.u == 0) {
            z3 = true;
        }
        return kf3Var.a.b(z3);
    }

    @Override
    public final void release() {
        hl8 hl8Var = this.k;
        if (hl8Var.v == 2) {
            return;
        }
        zjb zjbVar = hl8Var.o;
        if (zjbVar != null) {
            zjbVar.h();
        }
        dnf dnfVar = hl8Var.p;
        if (dnfVar != null) {
            dnfVar.release();
        }
        hl8Var.t = null;
        hl8Var.v = (byte) 2;
    }

    @Override
    public final void s(jmf jmfVar) {
        hl8 hl8Var = this.k;
        hl8Var.q = jmfVar;
        hl8Var.e.k = jmfVar;
    }

    @Override
    public final boolean t() {
        return this.j;
    }

    @Override
    public final void u(int i, long j, qq4 qq4Var, List list) {
        long j2;
        a7i.q(this.j);
        this.b = vr5.q(list);
        boolean z = true;
        this.d = true;
        this.c = qq4Var;
        hl8 hl8Var = this.k;
        hl8Var.x = -9223372036854775807L;
        hl8Var.y = false;
        x(qq4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!hl8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        hl8Var.k.b(j4, new gl8(this.e + j, i, j4));
    }

    @Override
    public final void v() {
        hl8 hl8Var = this.k;
        kf3 kf3Var = hl8Var.e;
        if (hl8Var.k.u() == 0) {
            kf3Var.v();
            return;
        }
        wr wrVar = new wr();
        boolean z = true;
        while (hl8Var.k.u() > 0) {
            gl8 gl8Var = (gl8) hl8Var.k.m();
            gl8Var.getClass();
            if (z) {
                int i = gl8Var.b;
                if (i != 0 && i != 1) {
                    kf3Var.v();
                } else {
                    gl8Var = new gl8(gl8Var.a, 0, gl8Var.c);
                }
                z = false;
            }
            wrVar.b(gl8Var.c, gl8Var);
        }
        hl8Var.k = wrVar;
    }

    @Override
    public final void w(ej4 ej4Var) {
        this.h = ej4Var;
        this.i = mq3.a;
    }

    public final void x(qq4 qq4Var) {
        pq4 a = qq4Var.a();
        jm2 jm2Var = qq4Var.L;
        if (jm2Var == null || !jm2Var.f()) {
            jm2Var = jm2.h;
        }
        a.K = jm2Var;
        qq4 qq4Var2 = new qq4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        dnfVar.m(0, i2, qq4Var2, this.b, 0L);
    }
}
