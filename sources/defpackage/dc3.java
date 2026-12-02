package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class dc3 implements hl8, w37, ot3 {
    public final rmb a;
    public final uxb b;
    public final wxb c;
    public final qp d;
    public final SparseArray e;
    public cc6 f;
    public t84 h;
    public tmb n;
    public boolean r;

    public dc3(rmb rmbVar) {
        rmbVar.getClass();
        this.a = rmbVar;
        this.f = new cc6(hic.z().getThread());
        uxb uxbVar = new uxb();
        this.b = uxbVar;
        this.c = new wxb();
        ?? obj = new Object();
        obj.a = uxbVar;
        hs5 hs5Var = js5.b;
        obj.b = te9.e;
        obj.c = ye9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, il8 il8Var, il8 il8Var2) {
        if (i == 1) {
            this.r = false;
        }
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (js5) qpVar.b, (s37) qpVar.e, (uxb) qpVar.a);
        bk Q = Q();
        V(Q, 11, new ac3(Q, i, il8Var, il8Var2));
    }

    @Override
    public final void B(kx6 kx6Var) {
        bk Q = Q();
        V(Q, 14, new zb3(Q, kx6Var, (byte) 11));
    }

    @Override
    public final void C(kx6 kx6Var) {
        bk Q = Q();
        V(Q, 15, new cc3(Q, kx6Var, (byte) 5));
    }

    @Override
    public final void D(xxb xxbVar, int i) {
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (js5) qpVar.b, (s37) qpVar.e, (uxb) qpVar.a);
        qpVar.s(t84Var.y0());
        bk Q = Q();
        V(Q, 0, new cc3(Q, i));
    }

    @Override
    public final void E(f84 f84Var) {
        bk Q;
        s37 s37Var;
        if ((f84Var instanceof f84) && (s37Var = f84Var.r) != null) {
            Q = R(s37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dw2(Q, f84Var, (byte) 26));
    }

    @Override
    public final void F(f84 f84Var) {
        bk Q;
        s37 s37Var;
        if ((f84Var instanceof f84) && (s37Var = f84Var.r) != null) {
            Q = R(s37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dv2(Q, f84Var, (byte) 15));
    }

    @Override
    public final void G(te9 te9Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, te9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        bk Q = Q();
        V(Q, -1, new dw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, s37 s37Var) {
        bk T = T(i, s37Var);
        V(T, 1027, new zb3(T, (byte) 26));
    }

    @Override
    public final void J(uk8 uk8Var) {
        bk Q = Q();
        V(Q, 12, new dw2(Q, uk8Var, (byte) 17));
    }

    @Override
    public final void K(fl8 fl8Var) {
        bk Q = Q();
        V(Q, 13, new cc3(Q, fl8Var, (byte) 8));
    }

    @Override
    public final void L(ak7 ak7Var) {
        bk Q = Q();
        V(Q, 28, new dw2(Q, ak7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        bk U = U();
        V(U, 24, new zb3(U, i, i2));
    }

    @Override
    public final void N(int i, s37 s37Var, gl2 gl2Var) {
        bk T = T(i, s37Var);
        V(T, 1023, new cc3(T, gl2Var, (byte) 3));
    }

    @Override
    public final void O(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, int i2) {
        bk T = T(i, s37Var);
        V(T, 1000, new zb3(T, je6Var, gx6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        bk Q = Q();
        V(Q, 7, new dw2(Q, z));
    }

    public final bk Q() {
        return R((s37) this.d.d);
    }

    public final bk R(s37 s37Var) {
        xxb xxbVar;
        this.h.getClass();
        if (s37Var == null) {
            xxbVar = null;
        } else {
            xxbVar = (xxb) ((ye9) this.d.c).get(s37Var);
        }
        if (s37Var != null && xxbVar != null) {
            return S(xxbVar, xxbVar.g(s37Var.a, this.b).c, s37Var);
        }
        int l0 = this.h.l0();
        xxb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = xxb.a;
        }
        return S(y0, l0, null);
    }

    public final bk S(xxb xxbVar, int i, s37 s37Var) {
        s37 s37Var2;
        boolean z;
        if (xxbVar.p()) {
            s37Var2 = null;
        } else {
            s37Var2 = s37Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (xxbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (s37Var2 != null && s37Var2.c()) {
            if (z && this.h.k0() == s37Var2.b && this.h.L() == s37Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!xxbVar.p()) {
            j = hic.i0(xxbVar.m(i, this.c, 0L).k);
        }
        return new bk(elapsedRealtime, xxbVar, i, s37Var2, j, this.h.y0(), this.h.l0(), (s37) this.d.d, this.h.k(), this.h.o());
    }

    public final bk T(int i, s37 s37Var) {
        this.h.getClass();
        if (s37Var != null) {
            if (((xxb) ((ye9) this.d.c).get(s37Var)) != null) {
                return R(s37Var);
            }
            return S(xxb.a, i, s37Var);
        }
        xxb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = xxb.a;
        }
        return S(y0, i, null);
    }

    public final bk U() {
        return R((s37) this.d.f);
    }

    public final void V(bk bkVar, int i, zb6 zb6Var) {
        this.e.put(i, bkVar);
        this.f.e(i, zb6Var);
    }

    public final void W(t84 t84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((js5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        this.h = t84Var;
        this.n = this.a.a(looper, null);
        cc6 cc6Var = this.f;
        e92 e92Var = new e92(this, t84Var, (byte) 19);
        rmb rmbVar = this.a;
        if (rmbVar == null) {
            z2 = false;
        }
        w2f.p(z2);
        this.f = new cc6(cc6Var.d, looper, looper.getThread(), rmbVar, e92Var, cc6Var.i);
    }

    @Override
    public final void a(imc imcVar) {
        bk U = U();
        V(U, 25, new bc3(U, imcVar));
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
    public final void h(int i, s37 s37Var, Exception exc) {
        bk T = T(i, s37Var);
        V(T, 1024, new zb3(T, exc, (byte) 17));
    }

    @Override
    public final void i(boolean z) {
        bk U = U();
        V(U, 23, new zb3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, s37 s37Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1004, new e92((Object) T, (Object) gx6Var, (byte) 20));
    }

    @Override
    public final void k(int i, s37 s37Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1005, new zb3(T, gx6Var, (byte) 25));
    }

    @Override
    public final void l(n00 n00Var) {
        bk U = U();
        V(U, 20, new dw2(U, n00Var, (byte) 20));
    }

    @Override
    public final void m(a8c a8cVar) {
        bk Q = Q();
        V(Q, 19, new zb3(Q, a8cVar, (byte) 28));
    }

    @Override
    public final void n(int i, s37 s37Var, int i2) {
        bk T = T(i, s37Var);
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
    public final void r(int i, cx6 cx6Var) {
        bk Q = Q();
        V(Q, 1, new cc3(Q, cx6Var, i));
    }

    @Override
    public final void s(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1002, new zb3(T, (Object) je6Var, (Object) gx6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        bk Q = Q();
        V(Q, 4, new zb3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1001, new zb3(T, (Object) je6Var, (Object) gx6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        bk Q = Q();
        V(Q, 9, new cc3(Q, z));
    }

    @Override
    public final void w(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        bk T = T(i, s37Var);
        V(T, 1003, new dv2(T, je6Var, gx6Var, iOException, z));
    }

    @Override
    public final void x(m63 m63Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, m63Var, (byte) 4));
    }

    @Override
    public final void y(int i, s37 s37Var) {
        bk T = T(i, s37Var);
        V(T, 1025, new cc3(T));
    }

    @Override
    public final void z(d8c d8cVar) {
        bk Q = Q();
        V(Q, 2, new dw2(Q, d8cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(gl8 gl8Var) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(int i) {
    }
}
