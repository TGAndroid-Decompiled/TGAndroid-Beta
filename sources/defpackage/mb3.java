package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class mb3 implements mi8, w17, vs3 {
    public final vjb a;
    public final zub b;
    public final bvb c;
    public final eq d;
    public final SparseArray e;
    public ca6 f;
    public v74 h;
    public xjb n;
    public boolean r;

    public mb3(vjb vjbVar) {
        vjbVar.getClass();
        this.a = vjbVar;
        this.f = new ca6(ifc.z().getThread());
        zub zubVar = new zub();
        this.b = zubVar;
        this.c = new bvb();
        ?? obj = new Object();
        obj.a = zubVar;
        iq5 iq5Var = kq5.b;
        obj.b = bc9.e;
        obj.c = gc9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, ni8 ni8Var, ni8 ni8Var2) {
        if (i == 1) {
            this.r = false;
        }
        v74 v74Var = this.h;
        v74Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(v74Var, (kq5) eqVar.b, (s17) eqVar.e, (zub) eqVar.a);
        uk Q = Q();
        V(Q, 11, new jb3(Q, i, ni8Var, ni8Var2));
    }

    @Override
    public final void B(lv6 lv6Var) {
        uk Q = Q();
        V(Q, 14, new ib3(Q, lv6Var, (byte) 11));
    }

    @Override
    public final void C(lv6 lv6Var) {
        uk Q = Q();
        V(Q, 15, new lb3(Q, lv6Var, (byte) 5));
    }

    @Override
    public final void D(cvb cvbVar, int i) {
        v74 v74Var = this.h;
        v74Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(v74Var, (kq5) eqVar.b, (s17) eqVar.e, (zub) eqVar.a);
        eqVar.s(v74Var.y0());
        uk Q = Q();
        V(Q, 0, new lb3(Q, i));
    }

    @Override
    public final void E(i74 i74Var) {
        uk Q;
        s17 s17Var;
        if ((i74Var instanceof i74) && (s17Var = i74Var.r) != null) {
            Q = R(s17Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new mv2(Q, i74Var, (byte) 26));
    }

    @Override
    public final void F(i74 i74Var) {
        uk Q;
        s17 s17Var;
        if ((i74Var instanceof i74) && (s17Var = i74Var.r) != null) {
            Q = R(s17Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new uh2(Q, i74Var, (byte) 17));
    }

    @Override
    public final void G(bc9 bc9Var) {
        uk Q = Q();
        V(Q, 27, new ib3(Q, bc9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        uk Q = Q();
        V(Q, -1, new mv2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, s17 s17Var) {
        uk T = T(i, s17Var);
        V(T, 1027, new ib3(T, (byte) 26));
    }

    @Override
    public final void J(zh8 zh8Var) {
        uk Q = Q();
        V(Q, 12, new mv2(Q, zh8Var, (byte) 17));
    }

    @Override
    public final void K(ki8 ki8Var) {
        uk Q = Q();
        V(Q, 13, new lb3(Q, ki8Var, (byte) 8));
    }

    @Override
    public final void L(yh7 yh7Var) {
        uk Q = Q();
        V(Q, 28, new mv2(Q, yh7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        uk U = U();
        V(U, 24, new ib3(U, i, i2));
    }

    @Override
    public final void N(int i, s17 s17Var, yk2 yk2Var) {
        uk T = T(i, s17Var);
        V(T, 1023, new lb3(T, yk2Var, (byte) 3));
    }

    @Override
    public final void O(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, int i2) {
        uk T = T(i, s17Var);
        V(T, 1000, new ib3(T, ic6Var, hv6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        uk Q = Q();
        V(Q, 7, new mv2(Q, z));
    }

    public final uk Q() {
        return R((s17) this.d.d);
    }

    public final uk R(s17 s17Var) {
        cvb cvbVar;
        this.h.getClass();
        if (s17Var == null) {
            cvbVar = null;
        } else {
            cvbVar = (cvb) ((gc9) this.d.c).get(s17Var);
        }
        if (s17Var != null && cvbVar != null) {
            return S(cvbVar, cvbVar.g(s17Var.a, this.b).c, s17Var);
        }
        int l0 = this.h.l0();
        cvb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = cvb.a;
        }
        return S(y0, l0, null);
    }

    public final uk S(cvb cvbVar, int i, s17 s17Var) {
        s17 s17Var2;
        boolean z;
        if (cvbVar.p()) {
            s17Var2 = null;
        } else {
            s17Var2 = s17Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (cvbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (s17Var2 != null && s17Var2.c()) {
            if (z && this.h.k0() == s17Var2.b && this.h.L() == s17Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!cvbVar.p()) {
            j = ifc.i0(cvbVar.m(i, this.c, 0L).k);
        }
        return new uk(elapsedRealtime, cvbVar, i, s17Var2, j, this.h.y0(), this.h.l0(), (s17) this.d.d, this.h.k(), this.h.o());
    }

    public final uk T(int i, s17 s17Var) {
        this.h.getClass();
        if (s17Var != null) {
            if (((cvb) ((gc9) this.d.c).get(s17Var)) != null) {
                return R(s17Var);
            }
            return S(cvb.a, i, s17Var);
        }
        cvb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = cvb.a;
        }
        return S(y0, i, null);
    }

    public final uk U() {
        return R((s17) this.d.f);
    }

    public final void V(uk ukVar, int i, z96 z96Var) {
        this.e.put(i, ukVar);
        this.f.e(i, z96Var);
    }

    public final void W(v74 v74Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((kq5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        this.h = v74Var;
        this.n = this.a.a(looper, null);
        ca6 ca6Var = this.f;
        t82 t82Var = new t82(this, v74Var, (byte) 19);
        vjb vjbVar = this.a;
        if (vjbVar == null) {
            z2 = false;
        }
        kze.p(z2);
        this.f = new ca6(ca6Var.d, looper, looper.getThread(), vjbVar, t82Var, ca6Var.i);
    }

    @Override
    public final void a(ijc ijcVar) {
        uk U = U();
        V(U, 25, new kb3(U, ijcVar));
    }

    @Override
    public final void b(int i) {
        uk Q = Q();
        V(Q, 6, new mv2(Q, i));
    }

    @Override
    public final void d(int i) {
        uk U = U();
        V(U, 21, new ib3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        uk Q = Q();
        V(Q, 8, new ib3(Q, i, (byte) 3));
    }

    @Override
    public final void h(boolean z) {
        uk U = U();
        V(U, 23, new ib3(U, z, (byte) 29));
    }

    @Override
    public final void i(int i, s17 s17Var, Exception exc) {
        uk T = T(i, s17Var);
        V(T, 1024, new ib3(T, exc, (byte) 17));
    }

    @Override
    public final void j(int i, s17 s17Var, hv6 hv6Var) {
        uk T = T(i, s17Var);
        V(T, 1004, new t82((Object) T, (Object) hv6Var, (byte) 20));
    }

    @Override
    public final void k(int i, s17 s17Var, hv6 hv6Var) {
        uk T = T(i, s17Var);
        V(T, 1005, new ib3(T, hv6Var, (byte) 25));
    }

    @Override
    public final void l(o00 o00Var) {
        uk U = U();
        V(U, 20, new mv2(U, o00Var, (byte) 20));
    }

    @Override
    public final void m(d5c d5cVar) {
        uk Q = Q();
        V(Q, 19, new ib3(Q, d5cVar, (byte) 28));
    }

    @Override
    public final void n(int i, s17 s17Var, int i2) {
        uk T = T(i, s17Var);
        V(T, 1022, new ib3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        uk Q = Q();
        V(Q, 3, new ib3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        uk Q = Q();
        V(Q, 5, new mv2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        uk U = U();
        V(U, 22, new lb3(U, f));
    }

    @Override
    public final void r(int i, dv6 dv6Var) {
        uk Q = Q();
        V(Q, 1, new lb3(Q, dv6Var, i));
    }

    @Override
    public final void s(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        uk T = T(i, s17Var);
        V(T, 1002, new ib3(T, (Object) ic6Var, (Object) hv6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        uk Q = Q();
        V(Q, 4, new ib3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        uk T = T(i, s17Var);
        V(T, 1001, new ib3(T, (Object) ic6Var, (Object) hv6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        uk Q = Q();
        V(Q, 9, new lb3(Q, z));
    }

    @Override
    public final void w(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        uk T = T(i, s17Var);
        V(T, 1003, new uh2(T, ic6Var, hv6Var, iOException, z));
    }

    @Override
    public final void x(u53 u53Var) {
        uk Q = Q();
        V(Q, 27, new ib3(Q, u53Var, (byte) 4));
    }

    @Override
    public final void y(int i, s17 s17Var) {
        uk T = T(i, s17Var);
        V(T, 1025, new lb3(T));
    }

    @Override
    public final void z(g5c g5cVar) {
        uk Q = Q();
        V(Q, 2, new mv2(Q, g5cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(li8 li8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
