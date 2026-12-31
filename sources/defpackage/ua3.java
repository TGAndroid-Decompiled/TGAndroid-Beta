package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class ua3 implements ll8, o37, nt3 {
    public final xjb a;
    public final wye b;
    public final yye c;
    public final sq d;
    public final SparseArray e;
    public pb6 f;
    public e84 h;
    public zjb n;
    public boolean r;

    public ua3(xjb xjbVar) {
        xjbVar.getClass();
        this.a = xjbVar;
        this.f = new pb6(pjf.B());
        wye wyeVar = new wye();
        this.b = wyeVar;
        this.c = new yye();
        ?? obj = new Object();
        obj.a = wyeVar;
        mp4 mp4Var = vr5.b;
        obj.b = wd9.e;
        obj.c = be9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, ml8 ml8Var, ml8 ml8Var2) {
        if (i == 1) {
            this.r = false;
        }
        e84 e84Var = this.h;
        e84Var.getClass();
        sq sqVar = this.d;
        sqVar.d = sq.h(e84Var, (vr5) sqVar.b, (k37) sqVar.e, (wye) sqVar.a);
        cl Q = Q();
        V(Q, 11, new ra3(Q, i, ml8Var, ml8Var2));
    }

    @Override
    public final void B(ex6 ex6Var) {
        cl Q = Q();
        V(Q, 14, new qa3(Q, ex6Var, (byte) 15));
    }

    @Override
    public final void C(ex6 ex6Var) {
        cl Q = Q();
        V(Q, 15, new ta3(Q, ex6Var, (byte) 9));
    }

    @Override
    public final void D(zye zyeVar, int i) {
        e84 e84Var = this.h;
        e84Var.getClass();
        sq sqVar = this.d;
        sqVar.d = sq.h(e84Var, (vr5) sqVar.b, (k37) sqVar.e, (wye) sqVar.a);
        sqVar.v(e84Var.y0());
        cl Q = Q();
        V(Q, 0, new ta3(Q, i));
    }

    @Override
    public final void E(n74 n74Var) {
        cl Q;
        k37 k37Var;
        if ((n74Var instanceof n74) && (k37Var = n74Var.r) != null) {
            Q = R(k37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new qa3(Q, n74Var, (byte) 0));
    }

    @Override
    public final void F(n74 n74Var) {
        cl Q;
        k37 k37Var;
        if ((n74Var instanceof n74) && (k37Var = n74Var.r) != null) {
            Q = R(k37Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new mm2(Q, n74Var, (byte) 16));
    }

    @Override
    public final void G(wd9 wd9Var) {
        cl Q = Q();
        V(Q, 27, new qa3(Q, wd9Var, (byte) 4));
    }

    @Override
    public final void H(int i, k37 k37Var, ojh ojhVar) {
        cl T = T(i, k37Var);
        V(T, 1023, new ta3(T, ojhVar, (byte) 7));
    }

    @Override
    public final void I(int i, boolean z) {
        cl Q = Q();
        V(Q, -1, new wn2(Q, z, i));
    }

    @Override
    public final void J(int i, k37 k37Var) {
        cl T = T(i, k37Var);
        V(T, 1027, new ta3(T, (byte) 0));
    }

    @Override
    public final void K(xk8 xk8Var) {
        cl Q = Q();
        V(Q, 12, new wn2(Q, xk8Var, (byte) 21));
    }

    @Override
    public final void L(jl8 jl8Var) {
        cl Q = Q();
        V(Q, 13, new ta3(Q, jl8Var, (byte) 12));
    }

    @Override
    public final void M(ij7 ij7Var) {
        cl Q = Q();
        V(Q, 28, new wn2(Q, ij7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        cl U = U();
        V(U, 24, new qa3(U, i, i2));
    }

    @Override
    public final void O(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, int i2) {
        cl T = T(i, k37Var);
        V(T, 1000, new qa3(T, ud6Var, ax6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        cl Q = Q();
        V(Q, 7, new wn2(Q, z));
    }

    public final cl Q() {
        return R((k37) this.d.d);
    }

    public final cl R(k37 k37Var) {
        zye zyeVar;
        this.h.getClass();
        if (k37Var == null) {
            zyeVar = null;
        } else {
            zyeVar = (zye) ((be9) this.d.c).get(k37Var);
        }
        if (k37Var != null && zyeVar != null) {
            return S(zyeVar, zyeVar.g(k37Var.a, this.b).c, k37Var);
        }
        int l0 = this.h.l0();
        zye y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = zye.a;
        }
        return S(y0, l0, null);
    }

    public final cl S(zye zyeVar, int i, k37 k37Var) {
        k37 k37Var2;
        boolean z;
        if (zyeVar.p()) {
            k37Var2 = null;
        } else {
            k37Var2 = k37Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zyeVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (k37Var2 != null && k37Var2.c()) {
            if (z && this.h.k0() == k37Var2.b && this.h.L() == k37Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!zyeVar.p()) {
            j = pjf.n0(zyeVar.m(i, this.c, 0L).k);
        }
        return new cl(elapsedRealtime, zyeVar, i, k37Var2, j, this.h.y0(), this.h.l0(), (k37) this.d.d, this.h.k(), this.h.o());
    }

    public final cl T(int i, k37 k37Var) {
        this.h.getClass();
        if (k37Var != null) {
            if (((zye) ((be9) this.d.c).get(k37Var)) != null) {
                return R(k37Var);
            }
            return S(zye.a, i, k37Var);
        }
        zye y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = zye.a;
        }
        return S(y0, i, null);
    }

    public final cl U() {
        return R((k37) this.d.f);
    }

    public final void V(cl clVar, int i, mb6 mb6Var) {
        this.e.put(i, clVar);
        this.f.e(i, mb6Var);
    }

    public final void W(e84 e84Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((vr5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        this.h = e84Var;
        xjb xjbVar = this.a;
        this.n = xjbVar.a(looper, null);
        pb6 pb6Var = this.f;
        y72 y72Var = new y72(this, e84Var, (byte) 19);
        if (xjbVar == null) {
            z2 = false;
        }
        a7i.q(z2);
        this.f = new pb6(pb6Var.e, looper, looper.getThread(), xjbVar, y72Var, pb6Var.j);
    }

    @Override
    public final void a(int i, k37 k37Var, Exception exc) {
        cl T = T(i, k37Var);
        V(T, 1024, new qa3(T, exc, (byte) 21));
    }

    @Override
    public final void b(int i, k37 k37Var, ax6 ax6Var) {
        cl T = T(i, k37Var);
        V(T, 1004, new y72((Object) T, (Object) ax6Var, (byte) 20));
    }

    @Override
    public final void c(int i, k37 k37Var, ax6 ax6Var) {
        cl T = T(i, k37Var);
        V(T, 1005, new qa3(T, ax6Var, (byte) 29));
    }

    @Override
    public final void d(int i) {
        cl U = U();
        V(U, 21, new qa3(U, i, (byte) 25));
    }

    @Override
    public final void e(dpf dpfVar) {
        cl U = U();
        V(U, 25, new sa3(U, dpfVar));
    }

    @Override
    public final void f(int i) {
        cl Q = Q();
        V(Q, 6, new wn2(Q, i));
    }

    @Override
    public final void g(int i) {
        cl Q = Q();
        V(Q, 8, new qa3(Q, i, (byte) 7));
    }

    @Override
    public final void h(boolean z) {
        cl U = U();
        V(U, 23, new ta3(U, z, (byte) 3));
    }

    @Override
    public final void l(i10 i10Var) {
        cl U = U();
        V(U, 20, new wn2(U, i10Var, (byte) 24));
    }

    @Override
    public final void m(r8f r8fVar) {
        cl Q = Q();
        V(Q, 19, new ta3(Q, r8fVar, (byte) 2));
    }

    @Override
    public final void n(int i, k37 k37Var, int i2) {
        cl T = T(i, k37Var);
        V(T, 1022, new qa3(T, i2, (byte) 20));
    }

    @Override
    public final void o(boolean z) {
        cl Q = Q();
        V(Q, 3, new qa3(Q, z));
    }

    @Override
    public final void p(int i, boolean z) {
        cl Q = Q();
        V(Q, 5, new qa3(Q, z, i));
    }

    @Override
    public final void q(float f) {
        cl U = U();
        V(U, 22, new ta3(U, f));
    }

    @Override
    public final void r(int i, ww6 ww6Var) {
        cl Q = Q();
        V(Q, 1, new ta3(Q, ww6Var, i));
    }

    @Override
    public final void s(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        cl T = T(i, k37Var);
        V(T, 1002, new qa3(T, (Object) ud6Var, (Object) ax6Var, (byte) 18));
    }

    @Override
    public final void t(int i) {
        cl Q = Q();
        V(Q, 4, new qa3(Q, i, (byte) 6));
    }

    @Override
    public final void u(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        cl T = T(i, k37Var);
        V(T, 1001, new qa3(T, (Object) ud6Var, (Object) ax6Var, (byte) 22));
    }

    @Override
    public final void v(boolean z) {
        cl Q = Q();
        V(Q, 9, new ta3(Q, z, (byte) 10));
    }

    @Override
    public final void w(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        cl T = T(i, k37Var);
        V(T, 1003, new mm2(T, ud6Var, ax6Var, iOException, z));
    }

    @Override
    public final void x(w43 w43Var) {
        cl Q = Q();
        V(Q, 27, new qa3(Q, w43Var, (byte) 8));
    }

    @Override
    public final void y(int i, k37 k37Var) {
        cl T = T(i, k37Var);
        V(T, 1025, new ta3(T, (byte) 8));
    }

    @Override
    public final void z(t8f t8fVar) {
        cl Q = Q();
        V(Q, 2, new qa3(Q, t8fVar, (byte) 1));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void i(kl8 kl8Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void k(int i) {
    }
}
