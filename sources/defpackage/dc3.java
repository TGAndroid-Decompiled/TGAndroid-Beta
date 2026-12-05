package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class dc3 implements om8, h47, qt3 {
    public final eob a;
    public final kzb b;
    public final mzb c;
    public final rp d;
    public final SparseArray e;
    public nc6 f;
    public t84 h;
    public gob n;
    public boolean r;

    public dc3(eob eobVar) {
        eobVar.getClass();
        this.a = eobVar;
        this.f = new nc6(wjc.z().getThread());
        kzb kzbVar = new kzb();
        this.b = kzbVar;
        this.c = new mzb();
        ?? obj = new Object();
        obj.a = kzbVar;
        ps5 ps5Var = rs5.b;
        obj.b = yf9.e;
        obj.c = dg9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, pm8 pm8Var, pm8 pm8Var2) {
        if (i == 1) {
            this.r = false;
        }
        t84 t84Var = this.h;
        t84Var.getClass();
        rp rpVar = this.d;
        rpVar.d = rp.e(t84Var, (rs5) rpVar.b, (d47) rpVar.e, (kzb) rpVar.a);
        ck Q = Q();
        V(Q, 11, new ac3(Q, i, pm8Var, pm8Var2));
    }

    @Override
    public final void B(vx6 vx6Var) {
        ck Q = Q();
        V(Q, 14, new zb3(Q, vx6Var, (byte) 11));
    }

    @Override
    public final void C(vx6 vx6Var) {
        ck Q = Q();
        V(Q, 15, new cc3(Q, vx6Var, (byte) 5));
    }

    @Override
    public final void D(nzb nzbVar, int i) {
        t84 t84Var = this.h;
        t84Var.getClass();
        rp rpVar = this.d;
        rpVar.d = rp.e(t84Var, (rs5) rpVar.b, (d47) rpVar.e, (kzb) rpVar.a);
        rpVar.s(t84Var.y0());
        ck Q = Q();
        V(Q, 0, new cc3(Q, i));
    }

    @Override
    public final void E(f84 f84Var) {
        ck Q;
        d47 d47Var;
        if ((f84Var instanceof f84) && (d47Var = f84Var.r) != null) {
            Q = R(d47Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dw2(Q, f84Var, (byte) 26));
    }

    @Override
    public final void F(f84 f84Var) {
        ck Q;
        d47 d47Var;
        if ((f84Var instanceof f84) && (d47Var = f84Var.r) != null) {
            Q = R(d47Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dv2(Q, f84Var, (byte) 15));
    }

    @Override
    public final void G(yf9 yf9Var) {
        ck Q = Q();
        V(Q, 27, new zb3(Q, yf9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ck Q = Q();
        V(Q, -1, new dw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, d47 d47Var) {
        ck T = T(i, d47Var);
        V(T, 1027, new zb3(T, (byte) 26));
    }

    @Override
    public final void J(bm8 bm8Var) {
        ck Q = Q();
        V(Q, 12, new dw2(Q, bm8Var, (byte) 17));
    }

    @Override
    public final void K(mm8 mm8Var) {
        ck Q = Q();
        V(Q, 13, new cc3(Q, mm8Var, (byte) 8));
    }

    @Override
    public final void L(lk7 lk7Var) {
        ck Q = Q();
        V(Q, 28, new dw2(Q, lk7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ck U = U();
        V(U, 24, new zb3(U, i, i2));
    }

    @Override
    public final void N(int i, d47 d47Var, gl2 gl2Var) {
        ck T = T(i, d47Var);
        V(T, 1023, new cc3(T, gl2Var, (byte) 3));
    }

    @Override
    public final void O(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, int i2) {
        ck T = T(i, d47Var);
        V(T, 1000, new zb3(T, ue6Var, rx6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ck Q = Q();
        V(Q, 7, new dw2(Q, z));
    }

    public final ck Q() {
        return R((d47) this.d.d);
    }

    public final ck R(d47 d47Var) {
        nzb nzbVar;
        this.h.getClass();
        if (d47Var == null) {
            nzbVar = null;
        } else {
            nzbVar = (nzb) ((dg9) this.d.c).get(d47Var);
        }
        if (d47Var != null && nzbVar != null) {
            return S(nzbVar, nzbVar.g(d47Var.a, this.b).c, d47Var);
        }
        int l0 = this.h.l0();
        nzb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = nzb.a;
        }
        return S(y0, l0, null);
    }

    public final ck S(nzb nzbVar, int i, d47 d47Var) {
        d47 d47Var2;
        boolean z;
        if (nzbVar.p()) {
            d47Var2 = null;
        } else {
            d47Var2 = d47Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (nzbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (d47Var2 != null && d47Var2.c()) {
            if (z && this.h.k0() == d47Var2.b && this.h.L() == d47Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!nzbVar.p()) {
            j = wjc.i0(nzbVar.m(i, this.c, 0L).k);
        }
        return new ck(elapsedRealtime, nzbVar, i, d47Var2, j, this.h.y0(), this.h.l0(), (d47) this.d.d, this.h.k(), this.h.o());
    }

    public final ck T(int i, d47 d47Var) {
        this.h.getClass();
        if (d47Var != null) {
            if (((nzb) ((dg9) this.d.c).get(d47Var)) != null) {
                return R(d47Var);
            }
            return S(nzb.a, i, d47Var);
        }
        nzb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = nzb.a;
        }
        return S(y0, i, null);
    }

    public final ck U() {
        return R((d47) this.d.f);
    }

    public final void V(ck ckVar, int i, kc6 kc6Var) {
        this.e.put(i, ckVar);
        this.f.e(i, kc6Var);
    }

    public final void W(t84 t84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((rs5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        this.h = t84Var;
        this.n = this.a.a(looper, null);
        nc6 nc6Var = this.f;
        e92 e92Var = new e92(this, t84Var, (byte) 19);
        eob eobVar = this.a;
        if (eobVar == null) {
            z2 = false;
        }
        q4f.p(z2);
        this.f = new nc6(nc6Var.d, looper, looper.getThread(), eobVar, e92Var, nc6Var.i);
    }

    @Override
    public final void a(int i, d47 d47Var, Exception exc) {
        ck T = T(i, d47Var);
        V(T, 1024, new zb3(T, exc, (byte) 17));
    }

    @Override
    public final void b(ync yncVar) {
        ck U = U();
        V(U, 25, new bc3(U, yncVar));
    }

    @Override
    public final void c(int i) {
        ck Q = Q();
        V(Q, 6, new dw2(Q, i));
    }

    @Override
    public final void e(int i) {
        ck U = U();
        V(U, 21, new zb3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        ck Q = Q();
        V(Q, 8, new zb3(Q, i, (byte) 3));
    }

    @Override
    public final void i(boolean z) {
        ck U = U();
        V(U, 23, new zb3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, d47 d47Var, rx6 rx6Var) {
        ck T = T(i, d47Var);
        V(T, 1004, new e92((Object) T, (Object) rx6Var, (byte) 20));
    }

    @Override
    public final void k(int i, d47 d47Var, rx6 rx6Var) {
        ck T = T(i, d47Var);
        V(T, 1005, new zb3(T, rx6Var, (byte) 25));
    }

    @Override
    public final void l(o00 o00Var) {
        ck U = U();
        V(U, 20, new dw2(U, o00Var, (byte) 20));
    }

    @Override
    public final void m(o9c o9cVar) {
        ck Q = Q();
        V(Q, 19, new zb3(Q, o9cVar, (byte) 28));
    }

    @Override
    public final void n(int i, d47 d47Var, int i2) {
        ck T = T(i, d47Var);
        V(T, 1022, new zb3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        ck Q = Q();
        V(Q, 3, new zb3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        ck Q = Q();
        V(Q, 5, new dw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        ck U = U();
        V(U, 22, new cc3(U, f));
    }

    @Override
    public final void r(int i, nx6 nx6Var) {
        ck Q = Q();
        V(Q, 1, new cc3(Q, nx6Var, i));
    }

    @Override
    public final void s(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        ck T = T(i, d47Var);
        V(T, 1002, new zb3(T, (Object) ue6Var, (Object) rx6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ck Q = Q();
        V(Q, 4, new zb3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        ck T = T(i, d47Var);
        V(T, 1001, new zb3(T, (Object) ue6Var, (Object) rx6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ck Q = Q();
        V(Q, 9, new cc3(Q, z));
    }

    @Override
    public final void w(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        ck T = T(i, d47Var);
        V(T, 1003, new dv2(T, ue6Var, rx6Var, iOException, z));
    }

    @Override
    public final void x(m63 m63Var) {
        ck Q = Q();
        V(Q, 27, new zb3(Q, m63Var, (byte) 4));
    }

    @Override
    public final void y(int i, d47 d47Var) {
        ck T = T(i, d47Var);
        V(T, 1025, new cc3(T));
    }

    @Override
    public final void z(r9c r9cVar) {
        ck Q = Q();
        V(Q, 2, new dw2(Q, r9cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(nm8 nm8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void h(int i) {
    }
}
