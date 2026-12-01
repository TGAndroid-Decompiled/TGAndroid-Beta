package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class kb3 implements nk8, c37, us3 {
    public final ulb a;
    public final wwb b;
    public final ywb c;
    public final dp d;
    public final SparseArray e;
    public ib6 f;
    public y74 h;
    public wlb n;
    public boolean r;

    public kb3(ulb ulbVar) {
        ulbVar.getClass();
        this.a = ulbVar;
        this.f = new ib6(ghc.z().getThread());
        wwb wwbVar = new wwb();
        this.b = wwbVar;
        this.c = new ywb();
        ?? obj = new Object();
        obj.a = wwbVar;
        mr5 mr5Var = or5.b;
        obj.b = zd9.e;
        obj.c = ee9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, ok8 ok8Var, ok8 ok8Var2) {
        if (i == 1) {
            this.r = false;
        }
        y74 y74Var = this.h;
        y74Var.getClass();
        dp dpVar = this.d;
        dpVar.d = dp.e(y74Var, (or5) dpVar.b, (y27) dpVar.e, (wwb) dpVar.a);
        tj Q = Q();
        V(Q, 11, new hb3(Q, i, ok8Var, ok8Var2));
    }

    @Override
    public final void B(qw6 qw6Var) {
        tj Q = Q();
        V(Q, 14, new gb3(Q, qw6Var, (byte) 11));
    }

    @Override
    public final void C(qw6 qw6Var) {
        tj Q = Q();
        V(Q, 15, new jb3(Q, qw6Var, (byte) 5));
    }

    @Override
    public final void D(zwb zwbVar, int i) {
        y74 y74Var = this.h;
        y74Var.getClass();
        dp dpVar = this.d;
        dpVar.d = dp.e(y74Var, (or5) dpVar.b, (y27) dpVar.e, (wwb) dpVar.a);
        dpVar.s(y74Var.y0());
        tj Q = Q();
        V(Q, 0, new jb3(Q, i));
    }

    @Override
    public final void E(k74 k74Var) {
        tj Q;
        y27 y27Var;
        if ((k74Var instanceof k74) && (y27Var = k74Var.r) != null) {
            Q = R(y27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new kv2(Q, k74Var, (byte) 26));
    }

    @Override
    public final void F(k74 k74Var) {
        tj Q;
        y27 y27Var;
        if ((k74Var instanceof k74) && (y27Var = k74Var.r) != null) {
            Q = R(y27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ku2(Q, k74Var, (byte) 15));
    }

    @Override
    public final void G(zd9 zd9Var) {
        tj Q = Q();
        V(Q, 27, new gb3(Q, zd9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        tj Q = Q();
        V(Q, -1, new kv2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, y27 y27Var) {
        tj T = T(i, y27Var);
        V(T, 1027, new gb3(T, (byte) 26));
    }

    @Override
    public final void J(ak8 ak8Var) {
        tj Q = Q();
        V(Q, 12, new kv2(Q, ak8Var, (byte) 17));
    }

    @Override
    public final void K(lk8 lk8Var) {
        tj Q = Q();
        V(Q, 13, new jb3(Q, lk8Var, (byte) 8));
    }

    @Override
    public final void L(fj7 fj7Var) {
        tj Q = Q();
        V(Q, 28, new kv2(Q, fj7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        tj U = U();
        V(U, 24, new gb3(U, i, i2));
    }

    @Override
    public final void N(int i, y27 y27Var, tk2 tk2Var) {
        tj T = T(i, y27Var);
        V(T, 1023, new jb3(T, tk2Var, (byte) 3));
    }

    @Override
    public final void O(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, int i2) {
        tj T = T(i, y27Var);
        V(T, 1000, new gb3(T, od6Var, mw6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        tj Q = Q();
        V(Q, 7, new kv2(Q, z));
    }

    public final tj Q() {
        return R((y27) this.d.d);
    }

    public final tj R(y27 y27Var) {
        zwb zwbVar;
        this.h.getClass();
        if (y27Var == null) {
            zwbVar = null;
        } else {
            zwbVar = (zwb) ((ee9) this.d.c).get(y27Var);
        }
        if (y27Var != null && zwbVar != null) {
            return S(zwbVar, zwbVar.g(y27Var.a, this.b).c, y27Var);
        }
        int l0 = this.h.l0();
        zwb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = zwb.a;
        }
        return S(y0, l0, null);
    }

    public final tj S(zwb zwbVar, int i, y27 y27Var) {
        y27 y27Var2;
        boolean z;
        if (zwbVar.p()) {
            y27Var2 = null;
        } else {
            y27Var2 = y27Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zwbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (y27Var2 != null && y27Var2.c()) {
            if (z && this.h.k0() == y27Var2.b && this.h.L() == y27Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!zwbVar.p()) {
            j = ghc.i0(zwbVar.m(i, this.c, 0L).k);
        }
        return new tj(elapsedRealtime, zwbVar, i, y27Var2, j, this.h.y0(), this.h.l0(), (y27) this.d.d, this.h.k(), this.h.o());
    }

    public final tj T(int i, y27 y27Var) {
        this.h.getClass();
        if (y27Var != null) {
            if (((zwb) ((ee9) this.d.c).get(y27Var)) != null) {
                return R(y27Var);
            }
            return S(zwb.a, i, y27Var);
        }
        zwb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = zwb.a;
        }
        return S(y0, i, null);
    }

    public final tj U() {
        return R((y27) this.d.f);
    }

    public final void V(tj tjVar, int i, fb6 fb6Var) {
        this.e.put(i, tjVar);
        this.f.e(i, fb6Var);
    }

    public final void W(y74 y74Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((or5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        u1f.p(z);
        this.h = y74Var;
        this.n = this.a.a(looper, null);
        ib6 ib6Var = this.f;
        r82 r82Var = new r82(this, y74Var, (byte) 19);
        ulb ulbVar = this.a;
        if (ulbVar == null) {
            z2 = false;
        }
        u1f.p(z2);
        this.f = new ib6(ib6Var.d, looper, looper.getThread(), ulbVar, r82Var, ib6Var.i);
    }

    @Override
    public final void a(hlc hlcVar) {
        tj U = U();
        V(U, 25, new ib3(U, hlcVar));
    }

    @Override
    public final void b(int i) {
        tj Q = Q();
        V(Q, 6, new kv2(Q, i));
    }

    @Override
    public final void f(int i) {
        tj U = U();
        V(U, 21, new gb3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        tj Q = Q();
        V(Q, 8, new gb3(Q, i, (byte) 3));
    }

    @Override
    public final void h(int i, y27 y27Var, Exception exc) {
        tj T = T(i, y27Var);
        V(T, 1024, new gb3(T, exc, (byte) 17));
    }

    @Override
    public final void i(boolean z) {
        tj U = U();
        V(U, 23, new gb3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, y27 y27Var, mw6 mw6Var) {
        tj T = T(i, y27Var);
        V(T, 1004, new r82((Object) T, (Object) mw6Var, (byte) 20));
    }

    @Override
    public final void k(int i, y27 y27Var, mw6 mw6Var) {
        tj T = T(i, y27Var);
        V(T, 1005, new gb3(T, mw6Var, (byte) 25));
    }

    @Override
    public final void l(a00 a00Var) {
        tj U = U();
        V(U, 20, new kv2(U, a00Var, (byte) 20));
    }

    @Override
    public final void m(c7c c7cVar) {
        tj Q = Q();
        V(Q, 19, new gb3(Q, c7cVar, (byte) 28));
    }

    @Override
    public final void n(int i, y27 y27Var, int i2) {
        tj T = T(i, y27Var);
        V(T, 1022, new gb3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        tj Q = Q();
        V(Q, 3, new gb3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        tj Q = Q();
        V(Q, 5, new kv2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        tj U = U();
        V(U, 22, new jb3(U, f));
    }

    @Override
    public final void r(int i, iw6 iw6Var) {
        tj Q = Q();
        V(Q, 1, new jb3(Q, iw6Var, i));
    }

    @Override
    public final void s(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        tj T = T(i, y27Var);
        V(T, 1002, new gb3(T, (Object) od6Var, (Object) mw6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        tj Q = Q();
        V(Q, 4, new gb3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        tj T = T(i, y27Var);
        V(T, 1001, new gb3(T, (Object) od6Var, (Object) mw6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        tj Q = Q();
        V(Q, 9, new jb3(Q, z));
    }

    @Override
    public final void w(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        tj T = T(i, y27Var);
        V(T, 1003, new ku2(T, od6Var, mw6Var, iOException, z));
    }

    @Override
    public final void x(t53 t53Var) {
        tj Q = Q();
        V(Q, 27, new gb3(Q, t53Var, (byte) 4));
    }

    @Override
    public final void y(int i, y27 y27Var) {
        tj T = T(i, y27Var);
        V(T, 1025, new jb3(T));
    }

    @Override
    public final void z(f7c f7cVar) {
        tj Q = Q();
        V(Q, 2, new kv2(Q, f7cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(mk8 mk8Var) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(int i) {
    }
}
