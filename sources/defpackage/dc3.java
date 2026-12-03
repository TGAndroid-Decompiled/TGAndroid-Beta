package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class dc3 implements gl8, v37, ot3 {
    public final qmb a;
    public final txb b;
    public final vxb c;
    public final qp d;
    public final SparseArray e;
    public bc6 f;
    public t84 h;
    public smb n;
    public boolean r;

    public dc3(qmb qmbVar) {
        qmbVar.getClass();
        this.a = qmbVar;
        this.f = new bc6(gic.z().getThread());
        txb txbVar = new txb();
        this.b = txbVar;
        this.c = new vxb();
        ?? obj = new Object();
        obj.a = txbVar;
        gs5 gs5Var = is5.b;
        obj.b = se9.e;
        obj.c = xe9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, hl8 hl8Var, hl8 hl8Var2) {
        if (i == 1) {
            this.r = false;
        }
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (is5) qpVar.b, (r37) qpVar.e, (txb) qpVar.a);
        bk Q = Q();
        V(Q, 11, new ac3(Q, i, hl8Var, hl8Var2));
    }

    @Override
    public final void B(jx6 jx6Var) {
        bk Q = Q();
        V(Q, 14, new zb3(Q, jx6Var, (byte) 11));
    }

    @Override
    public final void C(jx6 jx6Var) {
        bk Q = Q();
        V(Q, 15, new cc3(Q, jx6Var, (byte) 5));
    }

    @Override
    public final void D(wxb wxbVar, int i) {
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (is5) qpVar.b, (r37) qpVar.e, (txb) qpVar.a);
        qpVar.s(t84Var.y0());
        bk Q = Q();
        V(Q, 0, new cc3(Q, i));
    }

    @Override
    public final void E(f84 f84Var) {
        bk Q;
        r37 r37Var;
        if ((f84Var instanceof f84) && (r37Var = f84Var.r) != null) {
            Q = R(r37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dw2(Q, f84Var, (byte) 26));
    }

    @Override
    public final void F(f84 f84Var) {
        bk Q;
        r37 r37Var;
        if ((f84Var instanceof f84) && (r37Var = f84Var.r) != null) {
            Q = R(r37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dv2(Q, f84Var, (byte) 15));
    }

    @Override
    public final void G(se9 se9Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, se9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        bk Q = Q();
        V(Q, -1, new dw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, r37 r37Var) {
        bk T = T(i, r37Var);
        V(T, 1027, new zb3(T, (byte) 26));
    }

    @Override
    public final void J(tk8 tk8Var) {
        bk Q = Q();
        V(Q, 12, new dw2(Q, tk8Var, (byte) 17));
    }

    @Override
    public final void K(el8 el8Var) {
        bk Q = Q();
        V(Q, 13, new cc3(Q, el8Var, (byte) 8));
    }

    @Override
    public final void L(zj7 zj7Var) {
        bk Q = Q();
        V(Q, 28, new dw2(Q, zj7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        bk U = U();
        V(U, 24, new zb3(U, i, i2));
    }

    @Override
    public final void N(int i, r37 r37Var, gl2 gl2Var) {
        bk T = T(i, r37Var);
        V(T, 1023, new cc3(T, gl2Var, (byte) 3));
    }

    @Override
    public final void O(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, int i2) {
        bk T = T(i, r37Var);
        V(T, 1000, new zb3(T, ie6Var, fx6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        bk Q = Q();
        V(Q, 7, new dw2(Q, z));
    }

    public final bk Q() {
        return R((r37) this.d.d);
    }

    public final bk R(r37 r37Var) {
        wxb wxbVar;
        this.h.getClass();
        if (r37Var == null) {
            wxbVar = null;
        } else {
            wxbVar = (wxb) ((xe9) this.d.c).get(r37Var);
        }
        if (r37Var != null && wxbVar != null) {
            return S(wxbVar, wxbVar.g(r37Var.a, this.b).c, r37Var);
        }
        int l0 = this.h.l0();
        wxb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = wxb.a;
        }
        return S(y0, l0, null);
    }

    public final bk S(wxb wxbVar, int i, r37 r37Var) {
        r37 r37Var2;
        boolean z;
        if (wxbVar.p()) {
            r37Var2 = null;
        } else {
            r37Var2 = r37Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (wxbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (r37Var2 != null && r37Var2.c()) {
            if (z && this.h.k0() == r37Var2.b && this.h.L() == r37Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!wxbVar.p()) {
            j = gic.i0(wxbVar.m(i, this.c, 0L).k);
        }
        return new bk(elapsedRealtime, wxbVar, i, r37Var2, j, this.h.y0(), this.h.l0(), (r37) this.d.d, this.h.k(), this.h.o());
    }

    public final bk T(int i, r37 r37Var) {
        this.h.getClass();
        if (r37Var != null) {
            if (((wxb) ((xe9) this.d.c).get(r37Var)) != null) {
                return R(r37Var);
            }
            return S(wxb.a, i, r37Var);
        }
        wxb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = wxb.a;
        }
        return S(y0, i, null);
    }

    public final bk U() {
        return R((r37) this.d.f);
    }

    public final void V(bk bkVar, int i, yb6 yb6Var) {
        this.e.put(i, bkVar);
        this.f.e(i, yb6Var);
    }

    public final void W(t84 t84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((is5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        this.h = t84Var;
        this.n = this.a.a(looper, null);
        bc6 bc6Var = this.f;
        e92 e92Var = new e92(this, t84Var, (byte) 19);
        qmb qmbVar = this.a;
        if (qmbVar == null) {
            z2 = false;
        }
        v2f.p(z2);
        this.f = new bc6(bc6Var.d, looper, looper.getThread(), qmbVar, e92Var, bc6Var.i);
    }

    @Override
    public final void a(hmc hmcVar) {
        bk U = U();
        V(U, 25, new bc3(U, hmcVar));
    }

    @Override
    public final void b(int i) {
        bk Q = Q();
        V(Q, 6, new dw2(Q, i));
    }

    @Override
    public final void f(int i) {
        bk U = U();
        V(U, 21, new zb3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        bk Q = Q();
        V(Q, 8, new zb3(Q, i, (byte) 3));
    }

    @Override
    public final void h(int i, r37 r37Var, Exception exc) {
        bk T = T(i, r37Var);
        V(T, 1024, new zb3(T, exc, (byte) 17));
    }

    @Override
    public final void i(boolean z) {
        bk U = U();
        V(U, 23, new zb3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, r37 r37Var, fx6 fx6Var) {
        bk T = T(i, r37Var);
        V(T, 1004, new e92((Object) T, (Object) fx6Var, (byte) 20));
    }

    @Override
    public final void k(int i, r37 r37Var, fx6 fx6Var) {
        bk T = T(i, r37Var);
        V(T, 1005, new zb3(T, fx6Var, (byte) 25));
    }

    @Override
    public final void l(n00 n00Var) {
        bk U = U();
        V(U, 20, new dw2(U, n00Var, (byte) 20));
    }

    @Override
    public final void m(z7c z7cVar) {
        bk Q = Q();
        V(Q, 19, new zb3(Q, z7cVar, (byte) 28));
    }

    @Override
    public final void n(int i, r37 r37Var, int i2) {
        bk T = T(i, r37Var);
        V(T, 1022, new zb3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        bk Q = Q();
        V(Q, 3, new zb3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        bk Q = Q();
        V(Q, 5, new dw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        bk U = U();
        V(U, 22, new cc3(U, f));
    }

    @Override
    public final void r(int i, bx6 bx6Var) {
        bk Q = Q();
        V(Q, 1, new cc3(Q, bx6Var, i));
    }

    @Override
    public final void s(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        bk T = T(i, r37Var);
        V(T, 1002, new zb3(T, (Object) ie6Var, (Object) fx6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        bk Q = Q();
        V(Q, 4, new zb3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        bk T = T(i, r37Var);
        V(T, 1001, new zb3(T, (Object) ie6Var, (Object) fx6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        bk Q = Q();
        V(Q, 9, new cc3(Q, z));
    }

    @Override
    public final void w(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, IOException iOException, boolean z) {
        bk T = T(i, r37Var);
        V(T, 1003, new dv2(T, ie6Var, fx6Var, iOException, z));
    }

    @Override
    public final void x(m63 m63Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, m63Var, (byte) 4));
    }

    @Override
    public final void y(int i, r37 r37Var) {
        bk T = T(i, r37Var);
        V(T, 1025, new cc3(T));
    }

    @Override
    public final void z(c8c c8cVar) {
        bk Q = Q();
        V(Q, 2, new dw2(Q, c8cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(fl8 fl8Var) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(int i) {
    }
}
