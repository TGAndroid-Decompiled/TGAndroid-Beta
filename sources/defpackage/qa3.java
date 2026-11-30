package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class qa3 implements lj8, e27, as3 {
    public final skb a;
    public final uvb b;
    public final wvb c;
    public final ep d;
    public final SparseArray e;
    public ka6 f;
    public d74 h;
    public ukb n;
    public boolean r;

    public qa3(skb skbVar) {
        skbVar.getClass();
        this.a = skbVar;
        this.f = new ka6(egc.z().getThread());
        uvb uvbVar = new uvb();
        this.b = uvbVar;
        this.c = new wvb();
        ?? obj = new Object();
        obj.a = uvbVar;
        qq5 qq5Var = sq5.b;
        obj.b = yc9.e;
        obj.c = dd9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, mj8 mj8Var, mj8 mj8Var2) {
        if (i == 1) {
            this.r = false;
        }
        d74 d74Var = this.h;
        d74Var.getClass();
        ep epVar = this.d;
        epVar.d = ep.e(d74Var, (sq5) epVar.b, (a27) epVar.e, (uvb) epVar.a);
        uj Q = Q();
        V(Q, 11, new na3(Q, i, mj8Var, mj8Var2));
    }

    @Override
    public final void B(tv6 tv6Var) {
        uj Q = Q();
        V(Q, 14, new ma3(Q, tv6Var, (byte) 11));
    }

    @Override
    public final void C(tv6 tv6Var) {
        uj Q = Q();
        V(Q, 15, new pa3(Q, tv6Var, (byte) 5));
    }

    @Override
    public final void D(xvb xvbVar, int i) {
        d74 d74Var = this.h;
        d74Var.getClass();
        ep epVar = this.d;
        epVar.d = ep.e(d74Var, (sq5) epVar.b, (a27) epVar.e, (uvb) epVar.a);
        epVar.s(d74Var.y0());
        uj Q = Q();
        V(Q, 0, new pa3(Q, i));
    }

    @Override
    public final void E(p64 p64Var) {
        uj Q;
        a27 a27Var;
        if ((p64Var instanceof p64) && (a27Var = p64Var.r) != null) {
            Q = R(a27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ru2(Q, p64Var, (byte) 26));
    }

    @Override
    public final void F(p64 p64Var) {
        uj Q;
        a27 a27Var;
        if ((p64Var instanceof p64) && (a27Var = p64Var.r) != null) {
            Q = R(a27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new hu2(Q, p64Var, (byte) 14));
    }

    @Override
    public final void G(yc9 yc9Var) {
        uj Q = Q();
        V(Q, 27, new ma3(Q, yc9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        uj Q = Q();
        V(Q, -1, new ru2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, a27 a27Var) {
        uj T = T(i, a27Var);
        V(T, 1027, new ma3(T, (byte) 26));
    }

    @Override
    public final void J(yi8 yi8Var) {
        uj Q = Q();
        V(Q, 12, new ru2(Q, yi8Var, (byte) 17));
    }

    @Override
    public final void K(jj8 jj8Var) {
        uj Q = Q();
        V(Q, 13, new pa3(Q, jj8Var, (byte) 8));
    }

    @Override
    public final void L(fi7 fi7Var) {
        uj Q = Q();
        V(Q, 28, new ru2(Q, fi7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        uj U = U();
        V(U, 24, new ma3(U, i, i2));
    }

    @Override
    public final void N(int i, a27 a27Var, ak2 ak2Var) {
        uj T = T(i, a27Var);
        V(T, 1023, new pa3(T, ak2Var, (byte) 3));
    }

    @Override
    public final void O(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, int i2) {
        uj T = T(i, a27Var);
        V(T, 1000, new ma3(T, rc6Var, pv6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        uj Q = Q();
        V(Q, 7, new ru2(Q, z));
    }

    public final uj Q() {
        return R((a27) this.d.d);
    }

    public final uj R(a27 a27Var) {
        xvb xvbVar;
        this.h.getClass();
        if (a27Var == null) {
            xvbVar = null;
        } else {
            xvbVar = (xvb) ((dd9) this.d.c).get(a27Var);
        }
        if (a27Var != null && xvbVar != null) {
            return S(xvbVar, xvbVar.g(a27Var.a, this.b).c, a27Var);
        }
        int l0 = this.h.l0();
        xvb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = xvb.a;
        }
        return S(y0, l0, null);
    }

    public final uj S(xvb xvbVar, int i, a27 a27Var) {
        a27 a27Var2;
        boolean z;
        if (xvbVar.p()) {
            a27Var2 = null;
        } else {
            a27Var2 = a27Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (xvbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (a27Var2 != null && a27Var2.c()) {
            if (z && this.h.k0() == a27Var2.b && this.h.L() == a27Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!xvbVar.p()) {
            j = egc.i0(xvbVar.m(i, this.c, 0L).k);
        }
        return new uj(elapsedRealtime, xvbVar, i, a27Var2, j, this.h.y0(), this.h.l0(), (a27) this.d.d, this.h.k(), this.h.o());
    }

    public final uj T(int i, a27 a27Var) {
        this.h.getClass();
        if (a27Var != null) {
            if (((xvb) ((dd9) this.d.c).get(a27Var)) != null) {
                return R(a27Var);
            }
            return S(xvb.a, i, a27Var);
        }
        xvb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = xvb.a;
        }
        return S(y0, i, null);
    }

    public final uj U() {
        return R((a27) this.d.f);
    }

    public final void V(uj ujVar, int i, ha6 ha6Var) {
        this.e.put(i, ujVar);
        this.f.e(i, ha6Var);
    }

    public final void W(d74 d74Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((sq5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        this.h = d74Var;
        this.n = this.a.a(looper, null);
        ka6 ka6Var = this.f;
        x72 x72Var = new x72(this, d74Var, (byte) 19);
        skb skbVar = this.a;
        if (skbVar == null) {
            z2 = false;
        }
        u0f.p(z2);
        this.f = new ka6(ka6Var.d, looper, looper.getThread(), skbVar, x72Var, ka6Var.i);
    }

    @Override
    public final void a(fkc fkcVar) {
        uj U = U();
        V(U, 25, new oa3(U, fkcVar));
    }

    @Override
    public final void b(int i) {
        uj Q = Q();
        V(Q, 6, new ru2(Q, i));
    }

    @Override
    public final void d(int i) {
        uj U = U();
        V(U, 21, new ma3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        uj Q = Q();
        V(Q, 8, new ma3(Q, i, (byte) 3));
    }

    @Override
    public final void h(boolean z) {
        uj U = U();
        V(U, 23, new ma3(U, z, (byte) 29));
    }

    @Override
    public final void i(int i, a27 a27Var, Exception exc) {
        uj T = T(i, a27Var);
        V(T, 1024, new ma3(T, exc, (byte) 17));
    }

    @Override
    public final void j(int i, a27 a27Var, pv6 pv6Var) {
        uj T = T(i, a27Var);
        V(T, 1004, new x72((Object) T, (Object) pv6Var, (byte) 20));
    }

    @Override
    public final void k(int i, a27 a27Var, pv6 pv6Var) {
        uj T = T(i, a27Var);
        V(T, 1005, new ma3(T, pv6Var, (byte) 25));
    }

    @Override
    public final void l(nz nzVar) {
        uj U = U();
        V(U, 20, new ru2(U, nzVar, (byte) 20));
    }

    @Override
    public final void m(a6c a6cVar) {
        uj Q = Q();
        V(Q, 19, new ma3(Q, a6cVar, (byte) 28));
    }

    @Override
    public final void n(int i, a27 a27Var, int i2) {
        uj T = T(i, a27Var);
        V(T, 1022, new ma3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        uj Q = Q();
        V(Q, 3, new ma3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        uj Q = Q();
        V(Q, 5, new ru2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        uj U = U();
        V(U, 22, new pa3(U, f));
    }

    @Override
    public final void r(int i, lv6 lv6Var) {
        uj Q = Q();
        V(Q, 1, new pa3(Q, lv6Var, i));
    }

    @Override
    public final void s(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        uj T = T(i, a27Var);
        V(T, 1002, new ma3(T, (Object) rc6Var, (Object) pv6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        uj Q = Q();
        V(Q, 4, new ma3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        uj T = T(i, a27Var);
        V(T, 1001, new ma3(T, (Object) rc6Var, (Object) pv6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        uj Q = Q();
        V(Q, 9, new pa3(Q, z));
    }

    @Override
    public final void w(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        uj T = T(i, a27Var);
        V(T, 1003, new hu2(T, rc6Var, pv6Var, iOException, z));
    }

    @Override
    public final void x(y43 y43Var) {
        uj Q = Q();
        V(Q, 27, new ma3(Q, y43Var, (byte) 4));
    }

    @Override
    public final void y(int i, a27 a27Var) {
        uj T = T(i, a27Var);
        V(T, 1025, new pa3(T));
    }

    @Override
    public final void z(d6c d6cVar) {
        uj Q = Q();
        V(Q, 2, new ru2(Q, d6cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(kj8 kj8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
