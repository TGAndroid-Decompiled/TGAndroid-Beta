package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class lf3 implements cw8, uc7, hy3 {
    public final yzb a;
    public final ibc b;
    public final kbc c;
    public final fr d;
    public final SparseArray e;
    public il6 f;
    public yd4 h;
    public a0c n;
    public boolean r;

    public lf3(yzb yzbVar) {
        yzbVar.getClass();
        this.a = yzbVar;
        this.f = new il6(swc.B());
        ibc ibcVar = new ibc();
        this.b = ibcVar;
        this.c = new kbc();
        ?? obj = new Object();
        obj.a = ibcVar;
        zv4 zv4Var = x06.b;
        obj.b = zp9.e;
        obj.c = eq9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(tlc tlcVar) {
        pl Q = Q();
        V(Q, 2, new hf3(Q, tlcVar, (byte) 1));
    }

    @Override
    public final void B(int i, dw8 dw8Var, dw8 dw8Var2) {
        if (i == 1) {
            this.r = false;
        }
        yd4 yd4Var = this.h;
        yd4Var.getClass();
        fr frVar = this.d;
        frVar.d = fr.e(yd4Var, (x06) frVar.b, (qc7) frVar.e, (ibc) frVar.a);
        pl Q = Q();
        V(Q, 11, new if3(Q, i, dw8Var, dw8Var2));
    }

    @Override
    public final void C(l67 l67Var) {
        pl Q = Q();
        V(Q, 14, new hf3(Q, l67Var, (byte) 15));
    }

    @Override
    public final void D(l67 l67Var) {
        pl Q = Q();
        V(Q, 15, new kf3(Q, l67Var, (byte) 9));
    }

    @Override
    public final void E(lbc lbcVar, int i) {
        yd4 yd4Var = this.h;
        yd4Var.getClass();
        fr frVar = this.d;
        frVar.d = fr.e(yd4Var, (x06) frVar.b, (qc7) frVar.e, (ibc) frVar.a);
        frVar.s(yd4Var.y0());
        pl Q = Q();
        V(Q, 0, new kf3(Q, i));
    }

    @Override
    public final void F(hd4 hd4Var) {
        pl Q;
        qc7 qc7Var;
        if ((hd4Var instanceof hd4) && (qc7Var = hd4Var.r) != null) {
            Q = R(qc7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new hf3(Q, hd4Var, (byte) 0));
    }

    @Override
    public final void G(hd4 hd4Var) {
        pl Q;
        qc7 qc7Var;
        if ((hd4Var instanceof hd4) && (qc7Var = hd4Var.r) != null) {
            Q = R(qc7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new uq2(Q, hd4Var, (byte) 16));
    }

    @Override
    public final void H(zp9 zp9Var) {
        pl Q = Q();
        V(Q, 27, new hf3(Q, zp9Var, (byte) 4));
    }

    @Override
    public final void I(int i, boolean z) {
        pl Q = Q();
        V(Q, -1, new es2(Q, z, i));
    }

    @Override
    public final void J(int i, qc7 qc7Var) {
        pl T = T(i, qc7Var);
        V(T, 1027, new kf3(T, (byte) 0));
    }

    @Override
    public final void K(ov8 ov8Var) {
        pl Q = Q();
        V(Q, 12, new es2(Q, ov8Var, (byte) 21));
    }

    @Override
    public final void L(aw8 aw8Var) {
        pl Q = Q();
        V(Q, 13, new kf3(Q, aw8Var, (byte) 12));
    }

    @Override
    public final void M(ct7 ct7Var) {
        pl Q = Q();
        V(Q, 28, new es2(Q, ct7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        pl U = U();
        V(U, 24, new hf3(U, i, i2));
    }

    @Override
    public final void O(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, int i2) {
        pl T = T(i, qc7Var);
        V(T, 1000, new hf3(T, on6Var, h67Var, i2));
    }

    @Override
    public final void P(boolean z) {
        pl Q = Q();
        V(Q, 7, new es2(Q, z));
    }

    public final pl Q() {
        return R((qc7) this.d.d);
    }

    public final pl R(qc7 qc7Var) {
        lbc lbcVar;
        this.h.getClass();
        if (qc7Var == null) {
            lbcVar = null;
        } else {
            lbcVar = (lbc) ((eq9) this.d.c).get(qc7Var);
        }
        if (qc7Var != null && lbcVar != null) {
            return S(lbcVar, lbcVar.g(qc7Var.a, this.b).c, qc7Var);
        }
        int l0 = this.h.l0();
        lbc y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = lbc.a;
        }
        return S(y0, l0, null);
    }

    public final pl S(lbc lbcVar, int i, qc7 qc7Var) {
        qc7 qc7Var2;
        boolean z;
        if (lbcVar.p()) {
            qc7Var2 = null;
        } else {
            qc7Var2 = qc7Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (lbcVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (qc7Var2 != null && qc7Var2.c()) {
            if (z && this.h.k0() == qc7Var2.b && this.h.L() == qc7Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!lbcVar.p()) {
            j = swc.n0(lbcVar.m(i, this.c, 0L).k);
        }
        return new pl(elapsedRealtime, lbcVar, i, qc7Var2, j, this.h.y0(), this.h.l0(), (qc7) this.d.d, this.h.k(), this.h.o());
    }

    public final pl T(int i, qc7 qc7Var) {
        this.h.getClass();
        if (qc7Var != null) {
            if (((lbc) ((eq9) this.d.c).get(qc7Var)) != null) {
                return R(qc7Var);
            }
            return S(lbc.a, i, qc7Var);
        }
        lbc y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = lbc.a;
        }
        return S(y0, i, null);
    }

    public final pl U() {
        return R((qc7) this.d.f);
    }

    public final void V(pl plVar, int i, fl6 fl6Var) {
        this.e.put(i, plVar);
        this.f.e(i, fl6Var);
    }

    public final void W(yd4 yd4Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((x06) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        this.h = yd4Var;
        yzb yzbVar = this.a;
        this.n = yzbVar.a(looper, null);
        il6 il6Var = this.f;
        jb2 jb2Var = new jb2(this, yd4Var, (byte) 19);
        if (yzbVar == null) {
            z2 = false;
        }
        tjf.q(z2);
        this.f = new il6(il6Var.e, looper, looper.getThread(), yzbVar, jb2Var, il6Var.j);
    }

    @Override
    public final void a(int i, qc7 qc7Var, Exception exc) {
        pl T = T(i, qc7Var);
        V(T, 1024, new hf3(T, exc, (byte) 21));
    }

    @Override
    public final void b(a2d a2dVar) {
        pl U = U();
        V(U, 25, new jf3(U, a2dVar));
    }

    @Override
    public final void c(int i) {
        pl Q = Q();
        V(Q, 6, new es2(Q, i));
    }

    @Override
    public final void g(int i) {
        pl Q = Q();
        V(Q, 8, new hf3(Q, i, (byte) 7));
    }

    @Override
    public final void h(int i) {
        pl U = U();
        V(U, 21, new hf3(U, i, (byte) 25));
    }

    @Override
    public final void i(int i, qc7 qc7Var, h67 h67Var) {
        pl T = T(i, qc7Var);
        V(T, 1004, new jb2((Object) T, (Object) h67Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        pl U = U();
        V(U, 23, new kf3(U, z, (byte) 3));
    }

    @Override
    public final void k(int i, qc7 qc7Var, h67 h67Var) {
        pl T = T(i, qc7Var);
        V(T, 1005, new hf3(T, h67Var, (byte) 29));
    }

    @Override
    public final void l(e20 e20Var) {
        pl U = U();
        V(U, 20, new es2(U, e20Var, (byte) 24));
    }

    @Override
    public final void m(int i, qc7 qc7Var, f6g f6gVar) {
        pl T = T(i, qc7Var);
        V(T, 1023, new kf3(T, f6gVar, (byte) 7));
    }

    @Override
    public final void n(qlc qlcVar) {
        pl Q = Q();
        V(Q, 19, new kf3(Q, qlcVar, (byte) 2));
    }

    @Override
    public final void o(int i, qc7 qc7Var, int i2) {
        pl T = T(i, qc7Var);
        V(T, 1022, new hf3(T, i2, (byte) 20));
    }

    @Override
    public final void p(boolean z) {
        pl Q = Q();
        V(Q, 3, new hf3(Q, z));
    }

    @Override
    public final void q(int i, boolean z) {
        pl Q = Q();
        V(Q, 5, new hf3(Q, z, i));
    }

    @Override
    public final void r(float f) {
        pl U = U();
        V(U, 22, new kf3(U, f));
    }

    @Override
    public final void s(int i, d67 d67Var) {
        pl Q = Q();
        V(Q, 1, new kf3(Q, d67Var, i));
    }

    @Override
    public final void t(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        pl T = T(i, qc7Var);
        V(T, 1002, new hf3(T, (Object) on6Var, (Object) h67Var, (byte) 18));
    }

    @Override
    public final void u(int i) {
        pl Q = Q();
        V(Q, 4, new hf3(Q, i, (byte) 6));
    }

    @Override
    public final void v(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        pl T = T(i, qc7Var);
        V(T, 1001, new hf3(T, (Object) on6Var, (Object) h67Var, (byte) 22));
    }

    @Override
    public final void w(boolean z) {
        pl Q = Q();
        V(Q, 9, new kf3(Q, z, (byte) 10));
    }

    @Override
    public final void x(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        pl T = T(i, qc7Var);
        V(T, 1003, new uq2(T, on6Var, h67Var, iOException, z));
    }

    @Override
    public final void y(n93 n93Var) {
        pl Q = Q();
        V(Q, 27, new hf3(Q, n93Var, (byte) 8));
    }

    @Override
    public final void z(int i, qc7 qc7Var) {
        pl T = T(i, qc7Var);
        V(T, 1025, new kf3(T, (byte) 8));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(bw8 bw8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
