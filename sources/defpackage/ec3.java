package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class ec3 implements hl8, x37, pt3 {
    public final rmb a;
    public final txb b;
    public final vxb c;
    public final rp d;
    public final SparseArray e;
    public dc6 f;
    public u84 h;
    public tmb n;
    public boolean r;

    public ec3(rmb rmbVar) {
        rmbVar.getClass();
        this.a = rmbVar;
        this.f = new dc6(hic.z().getThread());
        txb txbVar = new txb();
        this.b = txbVar;
        this.c = new vxb();
        ?? obj = new Object();
        obj.a = txbVar;
        is5 is5Var = ks5.b;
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
        u84 u84Var = this.h;
        u84Var.getClass();
        rp rpVar = this.d;
        rpVar.d = rp.e(u84Var, (ks5) rpVar.b, (t37) rpVar.e, (txb) rpVar.a);
        ck Q = Q();
        V(Q, 11, new bc3(Q, i, il8Var, il8Var2));
    }

    @Override
    public final void B(lx6 lx6Var) {
        ck Q = Q();
        V(Q, 14, new ac3(Q, lx6Var, (byte) 11));
    }

    @Override
    public final void C(lx6 lx6Var) {
        ck Q = Q();
        V(Q, 15, new dc3(Q, lx6Var, (byte) 5));
    }

    @Override
    public final void D(wxb wxbVar, int i) {
        u84 u84Var = this.h;
        u84Var.getClass();
        rp rpVar = this.d;
        rpVar.d = rp.e(u84Var, (ks5) rpVar.b, (t37) rpVar.e, (txb) rpVar.a);
        rpVar.s(u84Var.y0());
        ck Q = Q();
        V(Q, 0, new dc3(Q, i));
    }

    @Override
    public final void E(g84 g84Var) {
        ck Q;
        t37 t37Var;
        if ((g84Var instanceof g84) && (t37Var = g84Var.r) != null) {
            Q = R(t37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ew2(Q, g84Var, (byte) 26));
    }

    @Override
    public final void F(g84 g84Var) {
        ck Q;
        t37 t37Var;
        if ((g84Var instanceof g84) && (t37Var = g84Var.r) != null) {
            Q = R(t37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ev2(Q, g84Var, (byte) 15));
    }

    @Override
    public final void G(te9 te9Var) {
        ck Q = Q();
        V(Q, 27, new ac3(Q, te9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ck Q = Q();
        V(Q, -1, new ew2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, t37 t37Var) {
        ck T = T(i, t37Var);
        V(T, 1027, new ac3(T, (byte) 26));
    }

    @Override
    public final void J(uk8 uk8Var) {
        ck Q = Q();
        V(Q, 12, new ew2(Q, uk8Var, (byte) 17));
    }

    @Override
    public final void K(fl8 fl8Var) {
        ck Q = Q();
        V(Q, 13, new dc3(Q, fl8Var, (byte) 8));
    }

    @Override
    public final void L(ak7 ak7Var) {
        ck Q = Q();
        V(Q, 28, new ew2(Q, ak7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ck U = U();
        V(U, 24, new ac3(U, i, i2));
    }

    @Override
    public final void N(int i, t37 t37Var, hl2 hl2Var) {
        ck T = T(i, t37Var);
        V(T, 1023, new dc3(T, hl2Var, (byte) 3));
    }

    @Override
    public final void O(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, int i2) {
        ck T = T(i, t37Var);
        V(T, 1000, new ac3(T, ke6Var, hx6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ck Q = Q();
        V(Q, 7, new ew2(Q, z));
    }

    public final ck Q() {
        return R((t37) this.d.d);
    }

    public final ck R(t37 t37Var) {
        wxb wxbVar;
        this.h.getClass();
        if (t37Var == null) {
            wxbVar = null;
        } else {
            wxbVar = (wxb) ((ye9) this.d.c).get(t37Var);
        }
        if (t37Var != null && wxbVar != null) {
            return S(wxbVar, wxbVar.g(t37Var.a, this.b).c, t37Var);
        }
        int l0 = this.h.l0();
        wxb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = wxb.a;
        }
        return S(y0, l0, null);
    }

    public final ck S(wxb wxbVar, int i, t37 t37Var) {
        t37 t37Var2;
        boolean z;
        if (wxbVar.p()) {
            t37Var2 = null;
        } else {
            t37Var2 = t37Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (wxbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (t37Var2 != null && t37Var2.c()) {
            if (z && this.h.k0() == t37Var2.b && this.h.L() == t37Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!wxbVar.p()) {
            j = hic.i0(wxbVar.m(i, this.c, 0L).k);
        }
        return new ck(elapsedRealtime, wxbVar, i, t37Var2, j, this.h.y0(), this.h.l0(), (t37) this.d.d, this.h.k(), this.h.o());
    }

    public final ck T(int i, t37 t37Var) {
        this.h.getClass();
        if (t37Var != null) {
            if (((wxb) ((ye9) this.d.c).get(t37Var)) != null) {
                return R(t37Var);
            }
            return S(wxb.a, i, t37Var);
        }
        wxb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = wxb.a;
        }
        return S(y0, i, null);
    }

    public final ck U() {
        return R((t37) this.d.f);
    }

    public final void V(ck ckVar, int i, ac6 ac6Var) {
        this.e.put(i, ckVar);
        this.f.e(i, ac6Var);
    }

    public final void W(u84 u84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((ks5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        this.h = u84Var;
        this.n = this.a.a(looper, null);
        dc6 dc6Var = this.f;
        f92 f92Var = new f92(this, u84Var, (byte) 19);
        rmb rmbVar = this.a;
        if (rmbVar == null) {
            z2 = false;
        }
        v2f.p(z2);
        this.f = new dc6(dc6Var.d, looper, looper.getThread(), rmbVar, f92Var, dc6Var.i);
    }

    @Override
    public final void a(imc imcVar) {
        ck U = U();
        V(U, 25, new cc3(U, imcVar));
    }

    @Override
    public final void b(int i) {
        ck Q = Q();
        V(Q, 6, new ew2(Q, i));
    }

    @Override
    public final void f(int i) {
        ck U = U();
        V(U, 21, new ac3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        ck Q = Q();
        V(Q, 8, new ac3(Q, i, (byte) 3));
    }

    @Override
    public final void h(int i, t37 t37Var, Exception exc) {
        ck T = T(i, t37Var);
        V(T, 1024, new ac3(T, exc, (byte) 17));
    }

    @Override
    public final void i(boolean z) {
        ck U = U();
        V(U, 23, new ac3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, t37 t37Var, hx6 hx6Var) {
        ck T = T(i, t37Var);
        V(T, 1004, new f92((Object) T, (Object) hx6Var, (byte) 20));
    }

    @Override
    public final void k(int i, t37 t37Var, hx6 hx6Var) {
        ck T = T(i, t37Var);
        V(T, 1005, new ac3(T, hx6Var, (byte) 25));
    }

    @Override
    public final void l(o00 o00Var) {
        ck U = U();
        V(U, 20, new ew2(U, o00Var, (byte) 20));
    }

    @Override
    public final void m(a8c a8cVar) {
        ck Q = Q();
        V(Q, 19, new ac3(Q, a8cVar, (byte) 28));
    }

    @Override
    public final void n(int i, t37 t37Var, int i2) {
        ck T = T(i, t37Var);
        V(T, 1022, new ac3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        ck Q = Q();
        V(Q, 3, new ac3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        ck Q = Q();
        V(Q, 5, new ew2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        ck U = U();
        V(U, 22, new dc3(U, f));
    }

    @Override
    public final void r(int i, dx6 dx6Var) {
        ck Q = Q();
        V(Q, 1, new dc3(Q, dx6Var, i));
    }

    @Override
    public final void s(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        ck T = T(i, t37Var);
        V(T, 1002, new ac3(T, (Object) ke6Var, (Object) hx6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ck Q = Q();
        V(Q, 4, new ac3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        ck T = T(i, t37Var);
        V(T, 1001, new ac3(T, (Object) ke6Var, (Object) hx6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ck Q = Q();
        V(Q, 9, new dc3(Q, z));
    }

    @Override
    public final void w(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        ck T = T(i, t37Var);
        V(T, 1003, new ev2(T, ke6Var, hx6Var, iOException, z));
    }

    @Override
    public final void x(n63 n63Var) {
        ck Q = Q();
        V(Q, 27, new ac3(Q, n63Var, (byte) 4));
    }

    @Override
    public final void y(int i, t37 t37Var) {
        ck T = T(i, t37Var);
        V(T, 1025, new dc3(T));
    }

    @Override
    public final void z(d8c d8cVar) {
        ck Q = Q();
        V(Q, 2, new ew2(Q, d8cVar, (byte) 27));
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
