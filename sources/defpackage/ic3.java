package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class ic3 implements no8, e67, cv3 {
    public final apb a;
    public final zme b;
    public final bne c;
    public final qq d;
    public final SparseArray e;
    public ze6 f;
    public ea4 h;
    public cpb n;
    public boolean r;

    public ic3(apb apbVar) {
        apbVar.getClass();
        this.a = apbVar;
        this.f = new ze6(t7f.B());
        zme zmeVar = new zme();
        this.b = zmeVar;
        this.c = new bne();
        ?? obj = new Object();
        obj.a = zmeVar;
        xr4 xr4Var = dv5.b;
        obj.b = oh9.e;
        obj.c = th9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(ixe ixeVar) {
        al Q = Q();
        V(Q, 2, new ec3(Q, ixeVar, (byte) 1));
    }

    @Override
    public final void B(int i, oo8 oo8Var, oo8 oo8Var2) {
        if (i == 1) {
            this.r = false;
        }
        ea4 ea4Var = this.h;
        ea4Var.getClass();
        qq qqVar = this.d;
        qqVar.d = qq.g(ea4Var, (dv5) qqVar.b, (a67) qqVar.e, (zme) qqVar.a);
        al Q = Q();
        V(Q, 11, new fc3(Q, i, oo8Var, oo8Var2));
    }

    @Override
    public final void C(vz6 vz6Var) {
        al Q = Q();
        V(Q, 14, new ec3(Q, vz6Var, (byte) 15));
    }

    @Override
    public final void D(vz6 vz6Var) {
        al Q = Q();
        V(Q, 15, new hc3(Q, vz6Var, (byte) 9));
    }

    @Override
    public final void E(cne cneVar, int i) {
        ea4 ea4Var = this.h;
        ea4Var.getClass();
        qq qqVar = this.d;
        qqVar.d = qq.g(ea4Var, (dv5) qqVar.b, (a67) qqVar.e, (zme) qqVar.a);
        qqVar.u(ea4Var.y0());
        al Q = Q();
        V(Q, 0, new hc3(Q, i));
    }

    @Override
    public final void F(n94 n94Var) {
        al Q;
        a67 a67Var;
        if ((n94Var instanceof n94) && (a67Var = n94Var.r) != null) {
            Q = R(a67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ec3(Q, n94Var, (byte) 0));
    }

    @Override
    public final void G(n94 n94Var) {
        al Q;
        a67 a67Var;
        if ((n94Var instanceof n94) && (a67Var = n94Var.r) != null) {
            Q = R(a67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new zn2(Q, n94Var, (byte) 16));
    }

    @Override
    public final void H(oh9 oh9Var) {
        al Q = Q();
        V(Q, 27, new ec3(Q, oh9Var, (byte) 4));
    }

    @Override
    public final void I(int i, boolean z) {
        al Q = Q();
        V(Q, -1, new jp2(Q, z, i));
    }

    @Override
    public final void J(int i, a67 a67Var) {
        al T = T(i, a67Var);
        V(T, 1027, new hc3(T, (byte) 0));
    }

    @Override
    public final void K(zn8 zn8Var) {
        al Q = Q();
        V(Q, 12, new jp2(Q, zn8Var, (byte) 21));
    }

    @Override
    public final void L(lo8 lo8Var) {
        al Q = Q();
        V(Q, 13, new hc3(Q, lo8Var, (byte) 12));
    }

    @Override
    public final void M(jm7 jm7Var) {
        al Q = Q();
        V(Q, 28, new jp2(Q, jm7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        al U = U();
        V(U, 24, new ec3(U, i, i2));
    }

    @Override
    public final void O(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        al T = T(i, a67Var);
        V(T, 1000, new ec3(T, eh6Var, rz6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        al Q = Q();
        V(Q, 7, new jp2(Q, z));
    }

    public final al Q() {
        return R((a67) this.d.d);
    }

    public final al R(a67 a67Var) {
        cne cneVar;
        this.h.getClass();
        if (a67Var == null) {
            cneVar = null;
        } else {
            cneVar = (cne) ((th9) this.d.c).get(a67Var);
        }
        if (a67Var != null && cneVar != null) {
            return S(cneVar, cneVar.g(a67Var.a, this.b).c, a67Var);
        }
        int l0 = this.h.l0();
        cne y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = cne.a;
        }
        return S(y0, l0, null);
    }

    public final al S(cne cneVar, int i, a67 a67Var) {
        a67 a67Var2;
        boolean z;
        if (cneVar.p()) {
            a67Var2 = null;
        } else {
            a67Var2 = a67Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (cneVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (a67Var2 != null && a67Var2.c()) {
            if (z && this.h.k0() == a67Var2.b && this.h.L() == a67Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!cneVar.p()) {
            j = t7f.n0(cneVar.m(i, this.c, 0L).k);
        }
        return new al(elapsedRealtime, cneVar, i, a67Var2, j, this.h.y0(), this.h.l0(), (a67) this.d.d, this.h.k(), this.h.o());
    }

    public final al T(int i, a67 a67Var) {
        this.h.getClass();
        if (a67Var != null) {
            if (((cne) ((th9) this.d.c).get(a67Var)) != null) {
                return R(a67Var);
            }
            return S(cne.a, i, a67Var);
        }
        cne y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = cne.a;
        }
        return S(y0, i, null);
    }

    public final al U() {
        return R((a67) this.d.f);
    }

    public final void V(al alVar, int i, we6 we6Var) {
        this.e.put(i, alVar);
        this.f.e(i, we6Var);
    }

    public final void W(ea4 ea4Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((dv5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        this.h = ea4Var;
        apb apbVar = this.a;
        this.n = apbVar.a(looper, null);
        ze6 ze6Var = this.f;
        e92 e92Var = new e92(this, ea4Var, (byte) 19);
        if (apbVar == null) {
            z2 = false;
        }
        evh.q(z2);
        this.f = new ze6(ze6Var.e, looper, looper.getThread(), apbVar, e92Var, ze6Var.j);
    }

    @Override
    public final void a(int i, a67 a67Var, Exception exc) {
        al T = T(i, a67Var);
        V(T, 1024, new ec3(T, exc, (byte) 21));
    }

    @Override
    public final void b(int i, a67 a67Var, rz6 rz6Var) {
        al T = T(i, a67Var);
        V(T, 1004, new e92((Object) T, (Object) rz6Var, (byte) 20));
    }

    @Override
    public final void c(int i) {
        al U = U();
        V(U, 21, new ec3(U, i, (byte) 25));
    }

    @Override
    public final void d(int i, a67 a67Var, rz6 rz6Var) {
        al T = T(i, a67Var);
        V(T, 1005, new ec3(T, rz6Var, (byte) 29));
    }

    @Override
    public final void e(edf edfVar) {
        al U = U();
        V(U, 25, new gc3(U, edfVar));
    }

    @Override
    public final void f(int i) {
        al Q = Q();
        V(Q, 6, new jp2(Q, i));
    }

    @Override
    public final void g(int i) {
        al Q = Q();
        V(Q, 8, new ec3(Q, i, (byte) 7));
    }

    @Override
    public final void h(boolean z) {
        al U = U();
        V(U, 23, new hc3(U, z, (byte) 3));
    }

    @Override
    public final void l(n10 n10Var) {
        al U = U();
        V(U, 20, new jp2(U, n10Var, (byte) 24));
    }

    @Override
    public final void m(fxe fxeVar) {
        al Q = Q();
        V(Q, 19, new hc3(Q, fxeVar, (byte) 2));
    }

    @Override
    public final void n(int i, a67 a67Var, int i2) {
        al T = T(i, a67Var);
        V(T, 1022, new ec3(T, i2, (byte) 20));
    }

    @Override
    public final void o(boolean z) {
        al Q = Q();
        V(Q, 3, new ec3(Q, z));
    }

    @Override
    public final void p(int i, boolean z) {
        al Q = Q();
        V(Q, 5, new ec3(Q, z, i));
    }

    @Override
    public final void q(float f) {
        al U = U();
        V(U, 22, new hc3(U, f));
    }

    @Override
    public final void r(int i, nz6 nz6Var) {
        al Q = Q();
        V(Q, 1, new hc3(Q, nz6Var, i));
    }

    @Override
    public final void s(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        al T = T(i, a67Var);
        V(T, 1002, new ec3(T, (Object) eh6Var, (Object) rz6Var, (byte) 18));
    }

    @Override
    public final void t(int i) {
        al Q = Q();
        V(Q, 4, new ec3(Q, i, (byte) 6));
    }

    @Override
    public final void u(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        al T = T(i, a67Var);
        V(T, 1001, new ec3(T, (Object) eh6Var, (Object) rz6Var, (byte) 22));
    }

    @Override
    public final void v(boolean z) {
        al Q = Q();
        V(Q, 9, new hc3(Q, z, (byte) 10));
    }

    @Override
    public final void w(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        al T = T(i, a67Var);
        V(T, 1003, new zn2(T, eh6Var, rz6Var, iOException, z));
    }

    @Override
    public final void x(int i, a67 a67Var, gn7 gn7Var) {
        al T = T(i, a67Var);
        V(T, 1023, new hc3(T, gn7Var, (byte) 7));
    }

    @Override
    public final void y(k63 k63Var) {
        al Q = Q();
        V(Q, 27, new ec3(Q, k63Var, (byte) 8));
    }

    @Override
    public final void z(int i, a67 a67Var) {
        al T = T(i, a67Var);
        V(T, 1025, new hc3(T, (byte) 8));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void i(mo8 mo8Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void k(int i) {
    }
}
