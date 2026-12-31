package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class kf3 implements cpf {
    public final umf a;
    public final vmf b;
    public final anf c;
    public final ArrayDeque d;
    public final fm4 e;
    public Surface f;
    public qq4 g;
    public long h;
    public zof i;
    public Executor j;
    public jmf k;

    public kf3(umf umfVar, vmf vmfVar, xjb xjbVar) {
        this.a = umfVar;
        this.b = vmfVar;
        umfVar.k = xjbVar;
        fm4 fm4Var = new fm4(new mm2(umfVar, (byte) 22));
        this.e = fm4Var;
        this.c = new anf(new e17(this), umfVar, vmfVar, fm4Var);
        this.d = new ArrayDeque();
        this.g = new qq4(new pq4());
        this.h = -9223372036854775807L;
        this.i = zof.F;
        this.j = new mc((byte) 2);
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
        anf anfVar = this.c;
        long j = anfVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            anfVar.i = Long.MIN_VALUE;
            anfVar.j = Long.MIN_VALUE;
        }
        anfVar.k = j;
    }

    @Override
    public final void c(float f) {
        this.a.g(f);
    }

    @Override
    public final boolean d() {
        anf anfVar = this.c;
        long j = anfVar.k;
        if (j != -9223372036854775807L && anfVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(Surface surface, ypa ypaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, apf apfVar) {
        this.d.add(apfVar);
        anf anfVar = this.c;
        anfVar.f.b(j);
        anfVar.i = j;
        anfVar.k = -9223372036854775807L;
        this.j.execute(new qb3(this, (byte) 5));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        umf umfVar = this.a;
        umfVar.d = false;
        umfVar.h = -9223372036854775807L;
        zmf zmfVar = umfVar.b;
        zmfVar.d = false;
        wmf wmfVar = zmfVar.c;
        if (wmfVar != null) {
            wmfVar.b();
        }
        zmfVar.a();
    }

    @Override
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void j(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void k(int i) {
        zmf zmfVar = this.a.b;
        if (zmfVar.i == i) {
            return;
        }
        zmfVar.i = i;
        zmfVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(qq4 qq4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            umf umfVar = this.a;
            umfVar.b.b();
            umfVar.f = -9223372036854775807L;
            umfVar.e = Math.min(umfVar.e, 1);
            umfVar.h = -9223372036854775807L;
            umfVar.m = false;
        }
        this.b.b();
        anf anfVar = this.c;
        wr wrVar = anfVar.d;
        xv4 xv4Var = anfVar.f;
        xv4Var.a = 0;
        xv4Var.b = -1;
        xv4Var.c = 0;
        anfVar.i = -9223372036854775807L;
        anfVar.j = -9223372036854775807L;
        anfVar.k = -9223372036854775807L;
        wr wrVar2 = anfVar.e;
        if (wrVar2.u() > 0) {
            if (wrVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            a7i.f(z2);
            while (wrVar2.u() > 1) {
                wrVar2.m();
            }
            Object m = wrVar2.m();
            m.getClass();
            anfVar.m = ((Long) m).longValue();
        }
        if (wrVar.u() > 0) {
            if (wrVar.u() > 0) {
                z3 = true;
            }
            a7i.f(z3);
            while (wrVar.u() > 1) {
                wrVar.m();
            }
            Object m2 = wrVar.m();
            m2.getClass();
            wrVar.b(0L, (dpf) m2);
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
        } catch (n74 e) {
            throw new bpf(e, this.g);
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
    public final void s(jmf jmfVar) {
        this.k = jmfVar;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(int i, long j, qq4 qq4Var, List list) {
        long j2;
        long j3;
        a7i.q(list.isEmpty());
        int i2 = qq4Var.A;
        int i3 = qq4Var.B;
        qq4 qq4Var2 = this.g;
        int i4 = qq4Var2.A;
        anf anfVar = this.c;
        if (i2 != i4 || i3 != qq4Var2.B) {
            wr wrVar = anfVar.d;
            long j4 = anfVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            wrVar.b(j2, new dpf(i2, i3));
        }
        float f = qq4Var.F;
        if (f != this.g.F) {
            fm4 fm4Var = this.e;
            fm4Var.f = f;
            fm4Var.a.c();
            fm4Var.b.c();
            fm4Var.c = false;
            fm4Var.d = -9223372036854775807L;
            fm4Var.e = 0;
            fm4Var.c();
        }
        this.g = qq4Var;
        if (j != this.h) {
            if (anfVar.f.c == 0) {
                anfVar.b.e(i);
                anfVar.m = j;
            } else {
                wr wrVar2 = anfVar.e;
                long j5 = anfVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                wrVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void v() {
        umf umfVar = this.a;
        if (umfVar.e == 0) {
            umfVar.e = 1;
        }
    }

    @Override
    public final void w(ej4 ej4Var) {
        this.i = ej4Var;
        this.j = mq3.a;
    }

    @Override
    public final void release() {
    }
}
