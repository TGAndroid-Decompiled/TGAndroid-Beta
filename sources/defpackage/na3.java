package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class na3 implements di8, d17, xr3 {
    public final ljb a;
    public final nub b;
    public final pub c;
    public final ep d;
    public final SparseArray e;
    public h96 f;
    public b74 h;
    public njb n;
    public boolean r;

    public na3(ljb ljbVar) {
        ljbVar.getClass();
        this.a = ljbVar;
        this.f = new h96(xec.z().getThread());
        nub nubVar = new nub();
        this.b = nubVar;
        this.c = new pub();
        ?? obj = new Object();
        obj.a = nubVar;
        mp5 mp5Var = op5.b;
        obj.b = rb9.e;
        obj.c = wb9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, ei8 ei8Var, ei8 ei8Var2) {
        if (i == 1) {
            this.r = false;
        }
        b74 b74Var = this.h;
        b74Var.getClass();
        ep epVar = this.d;
        epVar.d = ep.e(b74Var, (op5) epVar.b, (z07) epVar.e, (nub) epVar.a);
        tj Q = Q();
        V(Q, 11, new ka3(Q, i, ei8Var, ei8Var2));
    }

    @Override
    public final void B(ru6 ru6Var) {
        tj Q = Q();
        V(Q, 14, new ja3(Q, ru6Var, (byte) 9));
    }

    @Override
    public final void C(ru6 ru6Var) {
        tj Q = Q();
        V(Q, 15, new ma3(Q, ru6Var, (byte) 3));
    }

    @Override
    public final void D(qub qubVar, int i) {
        b74 b74Var = this.h;
        b74Var.getClass();
        ep epVar = this.d;
        epVar.d = ep.e(b74Var, (op5) epVar.b, (z07) epVar.e, (nub) epVar.a);
        epVar.q(b74Var.y0());
        tj Q = Q();
        V(Q, 0, new ma3(Q, i));
    }

    @Override
    public final void E(n64 n64Var) {
        tj Q;
        z07 z07Var;
        if ((n64Var instanceof n64) && (z07Var = n64Var.r) != null) {
            Q = R(z07Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new dz2(Q, n64Var, (byte) 24));
    }

    @Override
    public final void F(n64 n64Var) {
        tj Q;
        z07 z07Var;
        if ((n64Var instanceof n64) && (z07Var = n64Var.r) != null) {
            Q = R(z07Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new qt2(Q, n64Var, (byte) 15));
    }

    @Override
    public final void G(rb9 rb9Var) {
        tj Q = Q();
        V(Q, 27, new dz2(Q, rb9Var, (byte) 28));
    }

    @Override
    public final void H(int i, boolean z) {
        tj Q = Q();
        V(Q, -1, new dz2(Q, z, i, (byte) 17));
    }

    @Override
    public final void I(int i, z07 z07Var) {
        tj T = T(i, z07Var);
        V(T, 1027, new ja3(T, (byte) 24));
    }

    @Override
    public final void J(qh8 qh8Var) {
        tj Q = Q();
        V(Q, 12, new dz2(Q, qh8Var, (byte) 15));
    }

    @Override
    public final void K(bi8 bi8Var) {
        tj Q = Q();
        V(Q, 13, new ma3(Q, bi8Var, (byte) 6));
    }

    @Override
    public final void L(ch7 ch7Var) {
        tj Q = Q();
        V(Q, 28, new dz2(Q, ch7Var, (byte) 19));
    }

    @Override
    public final void M(int i, int i2) {
        tj U = U();
        V(U, 24, new ja3(U, i, i2));
    }

    @Override
    public final void N(int i, z07 z07Var, zj2 zj2Var) {
        tj T = T(i, z07Var);
        V(T, 1023, new ma3(T, zj2Var, (byte) 1));
    }

    @Override
    public final void O(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, int i2) {
        tj T = T(i, z07Var);
        V(T, 1000, new ja3(T, nb6Var, nu6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        tj Q = Q();
        V(Q, 7, new dz2(Q, z));
    }

    public final tj Q() {
        return R((z07) this.d.d);
    }

    public final tj R(z07 z07Var) {
        qub qubVar;
        this.h.getClass();
        if (z07Var == null) {
            qubVar = null;
        } else {
            qubVar = (qub) ((wb9) this.d.c).get(z07Var);
        }
        if (z07Var != null && qubVar != null) {
            return S(qubVar, qubVar.g(z07Var.a, this.b).c, z07Var);
        }
        int l0 = this.h.l0();
        qub y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = qub.a;
        }
        return S(y0, l0, null);
    }

    public final tj S(qub qubVar, int i, z07 z07Var) {
        z07 z07Var2;
        boolean z;
        if (qubVar.p()) {
            z07Var2 = null;
        } else {
            z07Var2 = z07Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (qubVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (z07Var2 != null && z07Var2.c()) {
            if (z && this.h.k0() == z07Var2.b && this.h.L() == z07Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!qubVar.p()) {
            j = xec.i0(qubVar.m(i, this.c, 0L).k);
        }
        return new tj(elapsedRealtime, qubVar, i, z07Var2, j, this.h.y0(), this.h.l0(), (z07) this.d.d, this.h.k(), this.h.o());
    }

    public final tj T(int i, z07 z07Var) {
        this.h.getClass();
        if (z07Var != null) {
            if (((qub) ((wb9) this.d.c).get(z07Var)) != null) {
                return R(z07Var);
            }
            return S(qub.a, i, z07Var);
        }
        qub y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = qub.a;
        }
        return S(y0, i, null);
    }

    public final tj U() {
        return R((z07) this.d.f);
    }

    public final void V(tj tjVar, int i, e96 e96Var) {
        this.e.put(i, tjVar);
        this.f.e(i, e96Var);
    }

    public final void W(b74 b74Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((op5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        this.h = b74Var;
        this.n = this.a.a(looper, null);
        h96 h96Var = this.f;
        w72 w72Var = new w72(this, b74Var, (byte) 19);
        ljb ljbVar = this.a;
        if (ljbVar == null) {
            z2 = false;
        }
        yye.p(z2);
        this.f = new h96(h96Var.d, looper, looper.getThread(), ljbVar, w72Var, h96Var.i);
    }

    @Override
    public final void a(xic xicVar) {
        tj U = U();
        V(U, 25, new la3(U, xicVar));
    }

    @Override
    public final void b(int i) {
        tj Q = Q();
        V(Q, 6, new dz2(Q, i, (byte) 22));
    }

    @Override
    public final void d(int i) {
        tj U = U();
        V(U, 21, new ja3(U, i, (byte) 19));
    }

    @Override
    public final void g(int i) {
        tj Q = Q();
        V(Q, 8, new ja3(Q, i, (byte) 1));
    }

    @Override
    public final void h(boolean z) {
        tj U = U();
        V(U, 23, new ja3(U, z, (byte) 27));
    }

    @Override
    public final void i(int i, z07 z07Var, Exception exc) {
        tj T = T(i, z07Var);
        V(T, 1024, new ja3(T, exc, (byte) 15));
    }

    @Override
    public final void j(int i, z07 z07Var, nu6 nu6Var) {
        tj T = T(i, z07Var);
        V(T, 1004, new w72((Object) T, (Object) nu6Var, (byte) 20));
    }

    @Override
    public final void k(int i, z07 z07Var, nu6 nu6Var) {
        tj T = T(i, z07Var);
        V(T, 1005, new ja3(T, nu6Var, (byte) 23));
    }

    @Override
    public final void l(nz nzVar) {
        tj U = U();
        V(U, 20, new dz2(U, nzVar, (byte) 18));
    }

    @Override
    public final void m(t4c t4cVar) {
        tj Q = Q();
        V(Q, 19, new ja3(Q, t4cVar, (byte) 26));
    }

    @Override
    public final void n(int i, z07 z07Var, int i2) {
        tj T = T(i, z07Var);
        V(T, 1022, new ja3(T, i2, (byte) 14));
    }

    @Override
    public final void o(boolean z) {
        tj Q = Q();
        V(Q, 3, new ja3(Q, z, (byte) 20));
    }

    @Override
    public final void p(int i, boolean z) {
        tj Q = Q();
        V(Q, 5, new dz2(Q, z, i, (byte) 26));
    }

    @Override
    public final void q(float f) {
        tj U = U();
        V(U, 22, new ma3(U, f));
    }

    @Override
    public final void r(int i, ju6 ju6Var) {
        tj Q = Q();
        V(Q, 1, new ma3(Q, ju6Var, i));
    }

    @Override
    public final void s(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        tj T = T(i, z07Var);
        V(T, 1002, new ja3(T, (Object) nb6Var, (Object) nu6Var, (byte) 12));
    }

    @Override
    public final void t(int i) {
        tj Q = Q();
        V(Q, 4, new ja3(Q, i, (byte) 0));
    }

    @Override
    public final void u(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        tj T = T(i, z07Var);
        V(T, 1001, new ja3(T, (Object) nb6Var, (Object) nu6Var, (byte) 16));
    }

    @Override
    public final void v(boolean z) {
        tj Q = Q();
        V(Q, 9, new ma3(Q, z));
    }

    @Override
    public final void w(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        tj T = T(i, z07Var);
        V(T, 1003, new qt2(T, nb6Var, nu6Var, iOException, z));
    }

    @Override
    public final void x(w43 w43Var) {
        tj Q = Q();
        V(Q, 27, new ja3(Q, w43Var, (byte) 2));
    }

    @Override
    public final void y(int i, z07 z07Var) {
        tj T = T(i, z07Var);
        V(T, 1025, new ma3(T));
    }

    @Override
    public final void z(w4c w4cVar) {
        tj Q = Q();
        V(Q, 2, new dz2(Q, w4cVar, (byte) 25));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(ci8 ci8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
