package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class lc3 implements sn8, f57, wt3 {
    public final epb a;
    public final g0c b;
    public final i0c c;
    public final dq d;
    public final SparseArray e;
    public wd6 f;
    public a94 h;
    public gpb n;
    public boolean r;

    public lc3(epb epbVar) {
        epbVar.getClass();
        this.a = epbVar;
        this.f = new wd6(nkc.z().getThread());
        g0c g0cVar = new g0c();
        this.b = g0cVar;
        this.c = new i0c();
        ?? obj = new Object();
        obj.a = g0cVar;
        zt5 zt5Var = bu5.b;
        obj.b = dh9.e;
        obj.c = ih9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, tn8 tn8Var, tn8 tn8Var2) {
        if (i == 1) {
            this.r = false;
        }
        a94 a94Var = this.h;
        a94Var.getClass();
        dq dqVar = this.d;
        dqVar.d = dq.e(a94Var, (bu5) dqVar.b, (b57) dqVar.e, (g0c) dqVar.a);
        nk Q = Q();
        V(Q, 11, new ic3(Q, i, tn8Var, tn8Var2));
    }

    @Override
    public final void B(uy6 uy6Var) {
        nk Q = Q();
        V(Q, 14, new hc3(Q, uy6Var, (byte) 11));
    }

    @Override
    public final void C(uy6 uy6Var) {
        nk Q = Q();
        V(Q, 15, new kc3(Q, uy6Var, (byte) 5));
    }

    @Override
    public final void D(j0c j0cVar, int i) {
        a94 a94Var = this.h;
        a94Var.getClass();
        dq dqVar = this.d;
        dqVar.d = dq.e(a94Var, (bu5) dqVar.b, (b57) dqVar.e, (g0c) dqVar.a);
        dqVar.s(a94Var.y0());
        nk Q = Q();
        V(Q, 0, new kc3(Q, i));
    }

    @Override
    public final void E(m84 m84Var) {
        nk Q;
        b57 b57Var;
        if ((m84Var instanceof m84) && (b57Var = m84Var.r) != null) {
            Q = R(b57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new lw2(Q, m84Var, (byte) 26));
    }

    @Override
    public final void F(m84 m84Var) {
        nk Q;
        b57 b57Var;
        if ((m84Var instanceof m84) && (b57Var = m84Var.r) != null) {
            Q = R(b57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new lv2(Q, m84Var, (byte) 15));
    }

    @Override
    public final void G(dh9 dh9Var) {
        nk Q = Q();
        V(Q, 27, new hc3(Q, dh9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        nk Q = Q();
        V(Q, -1, new lw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, b57 b57Var) {
        nk T = T(i, b57Var);
        V(T, 1027, new hc3(T, (byte) 26));
    }

    @Override
    public final void J(fn8 fn8Var) {
        nk Q = Q();
        V(Q, 12, new lw2(Q, fn8Var, (byte) 17));
    }

    @Override
    public final void K(qn8 qn8Var) {
        nk Q = Q();
        V(Q, 13, new kc3(Q, qn8Var, (byte) 8));
    }

    @Override
    public final void L(kl7 kl7Var) {
        nk Q = Q();
        V(Q, 28, new lw2(Q, kl7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        nk U = U();
        V(U, 24, new hc3(U, i, i2));
    }

    @Override
    public final void N(int i, b57 b57Var, pl2 pl2Var) {
        nk T = T(i, b57Var);
        V(T, 1023, new kc3(T, pl2Var, (byte) 3));
    }

    @Override
    public final void O(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, int i2) {
        nk T = T(i, b57Var);
        V(T, 1000, new hc3(T, dg6Var, qy6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        nk Q = Q();
        V(Q, 7, new lw2(Q, z));
    }

    public final nk Q() {
        return R((b57) this.d.d);
    }

    public final nk R(b57 b57Var) {
        j0c j0cVar;
        this.h.getClass();
        if (b57Var == null) {
            j0cVar = null;
        } else {
            j0cVar = (j0c) ((ih9) this.d.c).get(b57Var);
        }
        if (b57Var != null && j0cVar != null) {
            return S(j0cVar, j0cVar.g(b57Var.a, this.b).c, b57Var);
        }
        int l0 = this.h.l0();
        j0c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = j0c.a;
        }
        return S(y0, l0, null);
    }

    public final nk S(j0c j0cVar, int i, b57 b57Var) {
        b57 b57Var2;
        boolean z;
        if (j0cVar.p()) {
            b57Var2 = null;
        } else {
            b57Var2 = b57Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j0cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (b57Var2 != null && b57Var2.c()) {
            if (z && this.h.k0() == b57Var2.b && this.h.L() == b57Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!j0cVar.p()) {
            j = nkc.i0(j0cVar.m(i, this.c, 0L).k);
        }
        return new nk(elapsedRealtime, j0cVar, i, b57Var2, j, this.h.y0(), this.h.l0(), (b57) this.d.d, this.h.k(), this.h.o());
    }

    public final nk T(int i, b57 b57Var) {
        this.h.getClass();
        if (b57Var != null) {
            if (((j0c) ((ih9) this.d.c).get(b57Var)) != null) {
                return R(b57Var);
            }
            return S(j0c.a, i, b57Var);
        }
        j0c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = j0c.a;
        }
        return S(y0, i, null);
    }

    public final nk U() {
        return R((b57) this.d.f);
    }

    public final void V(nk nkVar, int i, td6 td6Var) {
        this.e.put(i, nkVar);
        this.f.e(i, td6Var);
    }

    public final void W(a94 a94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((bu5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        this.h = a94Var;
        this.n = this.a.a(looper, null);
        wd6 wd6Var = this.f;
        l92 l92Var = new l92(this, a94Var, (byte) 19);
        epb epbVar = this.a;
        if (epbVar == null) {
            z2 = false;
        }
        g5f.p(z2);
        this.f = new wd6(wd6Var.d, looper, looper.getThread(), epbVar, l92Var, wd6Var.i);
    }

    @Override
    public final void a(int i, b57 b57Var, Exception exc) {
        nk T = T(i, b57Var);
        V(T, 1024, new hc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(poc pocVar) {
        nk U = U();
        V(U, 25, new jc3(U, pocVar));
    }

    @Override
    public final void c(int i) {
        nk Q = Q();
        V(Q, 6, new lw2(Q, i));
    }

    @Override
    public final void d(int i) {
        nk U = U();
        V(U, 21, new hc3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        nk Q = Q();
        V(Q, 8, new hc3(Q, i, (byte) 3));
    }

    @Override
    public final void h(boolean z) {
        nk U = U();
        V(U, 23, new hc3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, b57 b57Var, qy6 qy6Var) {
        nk T = T(i, b57Var);
        V(T, 1004, new l92((Object) T, (Object) qy6Var, (byte) 20));
    }

    @Override
    public final void k(int i, b57 b57Var, qy6 qy6Var) {
        nk T = T(i, b57Var);
        V(T, 1005, new hc3(T, qy6Var, (byte) 25));
    }

    @Override
    public final void l(x00 x00Var) {
        nk U = U();
        V(U, 20, new lw2(U, x00Var, (byte) 20));
    }

    @Override
    public final void m(iac iacVar) {
        nk Q = Q();
        V(Q, 19, new hc3(Q, iacVar, (byte) 28));
    }

    @Override
    public final void n(int i, b57 b57Var, int i2) {
        nk T = T(i, b57Var);
        V(T, 1022, new hc3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        nk Q = Q();
        V(Q, 3, new hc3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        nk Q = Q();
        V(Q, 5, new lw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        nk U = U();
        V(U, 22, new kc3(U, f));
    }

    @Override
    public final void r(int i, my6 my6Var) {
        nk Q = Q();
        V(Q, 1, new kc3(Q, my6Var, i));
    }

    @Override
    public final void s(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        nk T = T(i, b57Var);
        V(T, 1002, new hc3(T, (Object) dg6Var, (Object) qy6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        nk Q = Q();
        V(Q, 4, new hc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        nk T = T(i, b57Var);
        V(T, 1001, new hc3(T, (Object) dg6Var, (Object) qy6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        nk Q = Q();
        V(Q, 9, new kc3(Q, z));
    }

    @Override
    public final void w(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        nk T = T(i, b57Var);
        V(T, 1003, new lv2(T, dg6Var, qy6Var, iOException, z));
    }

    @Override
    public final void x(u63 u63Var) {
        nk Q = Q();
        V(Q, 27, new hc3(Q, u63Var, (byte) 4));
    }

    @Override
    public final void y(int i, b57 b57Var) {
        nk T = T(i, b57Var);
        V(T, 1025, new kc3(T));
    }

    @Override
    public final void z(lac lacVar) {
        nk Q = Q();
        V(Q, 2, new lw2(Q, lacVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void e(rn8 rn8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void i(int i) {
    }
}
