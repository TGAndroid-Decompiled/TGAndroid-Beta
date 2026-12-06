package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class ic3 implements vm8, n47, ut3 {
    public final mob a;
    public final rzb b;
    public final tzb c;
    public final wp d;
    public final SparseArray e;
    public sc6 f;
    public x84 h;
    public oob n;
    public boolean r;

    public ic3(mob mobVar) {
        mobVar.getClass();
        this.a = mobVar;
        this.f = new sc6(dkc.z().getThread());
        rzb rzbVar = new rzb();
        this.b = rzbVar;
        this.c = new tzb();
        ?? obj = new Object();
        obj.a = rzbVar;
        ws5 ws5Var = ys5.b;
        obj.b = ig9.e;
        obj.c = ng9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, wm8 wm8Var, wm8 wm8Var2) {
        if (i == 1) {
            this.r = false;
        }
        x84 x84Var = this.h;
        x84Var.getClass();
        wp wpVar = this.d;
        wpVar.d = wp.e(x84Var, (ys5) wpVar.b, (j47) wpVar.e, (rzb) wpVar.a);
        ik Q = Q();
        V(Q, 11, new fc3(Q, i, wm8Var, wm8Var2));
    }

    @Override
    public final void B(by6 by6Var) {
        ik Q = Q();
        V(Q, 14, new ec3(Q, by6Var, (byte) 11));
    }

    @Override
    public final void C(by6 by6Var) {
        ik Q = Q();
        V(Q, 15, new hc3(Q, by6Var, (byte) 5));
    }

    @Override
    public final void D(uzb uzbVar, int i) {
        x84 x84Var = this.h;
        x84Var.getClass();
        wp wpVar = this.d;
        wpVar.d = wp.e(x84Var, (ys5) wpVar.b, (j47) wpVar.e, (rzb) wpVar.a);
        wpVar.s(x84Var.y0());
        ik Q = Q();
        V(Q, 0, new hc3(Q, i));
    }

    @Override
    public final void E(j84 j84Var) {
        ik Q;
        j47 j47Var;
        if ((j84Var instanceof j84) && (j47Var = j84Var.r) != null) {
            Q = R(j47Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new iw2(Q, j84Var, (byte) 26));
    }

    @Override
    public final void F(j84 j84Var) {
        ik Q;
        j47 j47Var;
        if ((j84Var instanceof j84) && (j47Var = j84Var.r) != null) {
            Q = R(j47Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new yv2(Q, j84Var, (byte) 14));
    }

    @Override
    public final void G(ig9 ig9Var) {
        ik Q = Q();
        V(Q, 27, new ec3(Q, ig9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ik Q = Q();
        V(Q, -1, new iw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, j47 j47Var) {
        ik T = T(i, j47Var);
        V(T, 1027, new ec3(T, (byte) 26));
    }

    @Override
    public final void J(im8 im8Var) {
        ik Q = Q();
        V(Q, 12, new iw2(Q, im8Var, (byte) 17));
    }

    @Override
    public final void K(tm8 tm8Var) {
        ik Q = Q();
        V(Q, 13, new hc3(Q, tm8Var, (byte) 8));
    }

    @Override
    public final void L(rk7 rk7Var) {
        ik Q = Q();
        V(Q, 28, new iw2(Q, rk7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ik U = U();
        V(U, 24, new ec3(U, i, i2));
    }

    @Override
    public final void N(int i, j47 j47Var, ll2 ll2Var) {
        ik T = T(i, j47Var);
        V(T, 1023, new hc3(T, ll2Var, (byte) 3));
    }

    @Override
    public final void O(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, int i2) {
        ik T = T(i, j47Var);
        V(T, 1000, new ec3(T, ze6Var, xx6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ik Q = Q();
        V(Q, 7, new iw2(Q, z));
    }

    public final ik Q() {
        return R((j47) this.d.d);
    }

    public final ik R(j47 j47Var) {
        uzb uzbVar;
        this.h.getClass();
        if (j47Var == null) {
            uzbVar = null;
        } else {
            uzbVar = (uzb) ((ng9) this.d.c).get(j47Var);
        }
        if (j47Var != null && uzbVar != null) {
            return S(uzbVar, uzbVar.g(j47Var.a, this.b).c, j47Var);
        }
        int l0 = this.h.l0();
        uzb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = uzb.a;
        }
        return S(y0, l0, null);
    }

    public final ik S(uzb uzbVar, int i, j47 j47Var) {
        j47 j47Var2;
        boolean z;
        if (uzbVar.p()) {
            j47Var2 = null;
        } else {
            j47Var2 = j47Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uzbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (j47Var2 != null && j47Var2.c()) {
            if (z && this.h.k0() == j47Var2.b && this.h.L() == j47Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!uzbVar.p()) {
            j = dkc.i0(uzbVar.m(i, this.c, 0L).k);
        }
        return new ik(elapsedRealtime, uzbVar, i, j47Var2, j, this.h.y0(), this.h.l0(), (j47) this.d.d, this.h.k(), this.h.o());
    }

    public final ik T(int i, j47 j47Var) {
        this.h.getClass();
        if (j47Var != null) {
            if (((uzb) ((ng9) this.d.c).get(j47Var)) != null) {
                return R(j47Var);
            }
            return S(uzb.a, i, j47Var);
        }
        uzb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = uzb.a;
        }
        return S(y0, i, null);
    }

    public final ik U() {
        return R((j47) this.d.f);
    }

    public final void V(ik ikVar, int i, pc6 pc6Var) {
        this.e.put(i, ikVar);
        this.f.e(i, pc6Var);
    }

    public final void W(x84 x84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((ys5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        this.h = x84Var;
        this.n = this.a.a(looper, null);
        sc6 sc6Var = this.f;
        j92 j92Var = new j92(this, x84Var, (byte) 19);
        mob mobVar = this.a;
        if (mobVar == null) {
            z2 = false;
        }
        u4f.p(z2);
        this.f = new sc6(sc6Var.d, looper, looper.getThread(), mobVar, j92Var, sc6Var.i);
    }

    @Override
    public final void a(int i, j47 j47Var, Exception exc) {
        ik T = T(i, j47Var);
        V(T, 1024, new ec3(T, exc, (byte) 17));
    }

    @Override
    public final void b(foc focVar) {
        ik U = U();
        V(U, 25, new gc3(U, focVar));
    }

    @Override
    public final void c(int i) {
        ik Q = Q();
        V(Q, 6, new iw2(Q, i));
    }

    @Override
    public final void d(int i) {
        ik U = U();
        V(U, 21, new ec3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        ik Q = Q();
        V(Q, 8, new ec3(Q, i, (byte) 3));
    }

    @Override
    public final void h(boolean z) {
        ik U = U();
        V(U, 23, new ec3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, j47 j47Var, xx6 xx6Var) {
        ik T = T(i, j47Var);
        V(T, 1004, new j92((Object) T, (Object) xx6Var, (byte) 20));
    }

    @Override
    public final void k(int i, j47 j47Var, xx6 xx6Var) {
        ik T = T(i, j47Var);
        V(T, 1005, new ec3(T, xx6Var, (byte) 25));
    }

    @Override
    public final void l(t00 t00Var) {
        ik U = U();
        V(U, 20, new iw2(U, t00Var, (byte) 20));
    }

    @Override
    public final void m(u9c u9cVar) {
        ik Q = Q();
        V(Q, 19, new ec3(Q, u9cVar, (byte) 28));
    }

    @Override
    public final void n(int i, j47 j47Var, int i2) {
        ik T = T(i, j47Var);
        V(T, 1022, new ec3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        ik Q = Q();
        V(Q, 3, new ec3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        ik Q = Q();
        V(Q, 5, new iw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        ik U = U();
        V(U, 22, new hc3(U, f));
    }

    @Override
    public final void r(int i, tx6 tx6Var) {
        ik Q = Q();
        V(Q, 1, new hc3(Q, tx6Var, i));
    }

    @Override
    public final void s(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        ik T = T(i, j47Var);
        V(T, 1002, new ec3(T, (Object) ze6Var, (Object) xx6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ik Q = Q();
        V(Q, 4, new ec3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        ik T = T(i, j47Var);
        V(T, 1001, new ec3(T, (Object) ze6Var, (Object) xx6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ik Q = Q();
        V(Q, 9, new hc3(Q, z));
    }

    @Override
    public final void w(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        ik T = T(i, j47Var);
        V(T, 1003, new yv2(T, ze6Var, xx6Var, iOException, z));
    }

    @Override
    public final void x(q63 q63Var) {
        ik Q = Q();
        V(Q, 27, new ec3(Q, q63Var, (byte) 4));
    }

    @Override
    public final void y(int i, j47 j47Var) {
        ik T = T(i, j47Var);
        V(T, 1025, new hc3(T));
    }

    @Override
    public final void z(x9c x9cVar) {
        ik Q = Q();
        V(Q, 2, new iw2(Q, x9cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void e(um8 um8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void i(int i) {
    }
}
