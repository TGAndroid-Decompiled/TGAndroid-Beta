package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class je3 implements pv8, wb7, bx3 {
    public final dzb a;
    public final rac b;
    public final tac c;
    public final fq d;
    public final SparseArray e;
    public bk6 f;
    public vc4 h;
    public fzb n;
    public boolean r;

    public je3(dzb dzbVar) {
        dzbVar.getClass();
        this.a = dzbVar;
        this.f = new bk6(ovc.B());
        rac racVar = new rac();
        this.b = racVar;
        this.c = new tac();
        ?? obj = new Object();
        obj.a = racVar;
        xu4 xu4Var = uz5.b;
        obj.b = hp9.e;
        obj.c = mp9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(ykc ykcVar) {
        pk Q = Q();
        V(Q, 2, new fe3(Q, ykcVar, (byte) 1));
    }

    @Override
    public final void B(int i, qv8 qv8Var, qv8 qv8Var2) {
        if (i == 1) {
            this.r = false;
        }
        vc4 vc4Var = this.h;
        vc4Var.getClass();
        fq fqVar = this.d;
        fqVar.d = fq.e(vc4Var, (uz5) fqVar.b, (sb7) fqVar.e, (rac) fqVar.a);
        pk Q = Q();
        V(Q, 11, new ge3(Q, i, qv8Var, qv8Var2));
    }

    @Override
    public final void C(o57 o57Var) {
        pk Q = Q();
        V(Q, 14, new fe3(Q, o57Var, (byte) 15));
    }

    @Override
    public final void D(o57 o57Var) {
        pk Q = Q();
        V(Q, 15, new ie3(Q, o57Var, (byte) 9));
    }

    @Override
    public final void E(uac uacVar, int i) {
        vc4 vc4Var = this.h;
        vc4Var.getClass();
        fq fqVar = this.d;
        fqVar.d = fq.e(vc4Var, (uz5) fqVar.b, (sb7) fqVar.e, (rac) fqVar.a);
        fqVar.s(vc4Var.y0());
        pk Q = Q();
        V(Q, 0, new ie3(Q, i));
    }

    @Override
    public final void F(dc4 dc4Var) {
        pk Q;
        sb7 sb7Var;
        if ((dc4Var instanceof dc4) && (sb7Var = dc4Var.r) != null) {
            Q = R(sb7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new fe3(Q, dc4Var, (byte) 0));
    }

    @Override
    public final void G(dc4 dc4Var) {
        pk Q;
        sb7 sb7Var;
        if ((dc4Var instanceof dc4) && (sb7Var = dc4Var.r) != null) {
            Q = R(sb7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new lz2(Q, dc4Var, (byte) 13));
    }

    @Override
    public final void H(hp9 hp9Var) {
        pk Q = Q();
        V(Q, 27, new fe3(Q, hp9Var, (byte) 4));
    }

    @Override
    public final void I(int i, boolean z) {
        pk Q = Q();
        V(Q, -1, new dr2(Q, z, i));
    }

    @Override
    public final void J(int i, sb7 sb7Var) {
        pk T = T(i, sb7Var);
        V(T, 1027, new ie3(T, (byte) 0));
    }

    @Override
    public final void K(bv8 bv8Var) {
        pk Q = Q();
        V(Q, 12, new dr2(Q, bv8Var, (byte) 21));
    }

    @Override
    public final void L(nv8 nv8Var) {
        pk Q = Q();
        V(Q, 13, new ie3(Q, nv8Var, (byte) 12));
    }

    @Override
    public final void M(es7 es7Var) {
        pk Q = Q();
        V(Q, 28, new dr2(Q, es7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        pk U = U();
        V(U, 24, new fe3(U, i, i2));
    }

    @Override
    public final void O(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, int i2) {
        pk T = T(i, sb7Var);
        V(T, 1000, new fe3(T, im6Var, k57Var, i2));
    }

    @Override
    public final void P(boolean z) {
        pk Q = Q();
        V(Q, 7, new dr2(Q, z));
    }

    public final pk Q() {
        return R((sb7) this.d.d);
    }

    public final pk R(sb7 sb7Var) {
        uac uacVar;
        this.h.getClass();
        if (sb7Var == null) {
            uacVar = null;
        } else {
            uacVar = (uac) ((mp9) this.d.c).get(sb7Var);
        }
        if (sb7Var != null && uacVar != null) {
            return S(uacVar, uacVar.g(sb7Var.a, this.b).c, sb7Var);
        }
        int l0 = this.h.l0();
        uac y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = uac.a;
        }
        return S(y0, l0, null);
    }

    public final pk S(uac uacVar, int i, sb7 sb7Var) {
        sb7 sb7Var2;
        boolean z;
        if (uacVar.p()) {
            sb7Var2 = null;
        } else {
            sb7Var2 = sb7Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uacVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (sb7Var2 != null && sb7Var2.c()) {
            if (z && this.h.k0() == sb7Var2.b && this.h.L() == sb7Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!uacVar.p()) {
            j = ovc.n0(uacVar.m(i, this.c, 0L).k);
        }
        return new pk(elapsedRealtime, uacVar, i, sb7Var2, j, this.h.y0(), this.h.l0(), (sb7) this.d.d, this.h.k(), this.h.o());
    }

    public final pk T(int i, sb7 sb7Var) {
        this.h.getClass();
        if (sb7Var != null) {
            if (((uac) ((mp9) this.d.c).get(sb7Var)) != null) {
                return R(sb7Var);
            }
            return S(uac.a, i, sb7Var);
        }
        uac y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = uac.a;
        }
        return S(y0, i, null);
    }

    public final pk U() {
        return R((sb7) this.d.f);
    }

    public final void V(pk pkVar, int i, yj6 yj6Var) {
        this.e.put(i, pkVar);
        this.f.e(i, yj6Var);
    }

    public final void W(vc4 vc4Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((uz5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        this.h = vc4Var;
        dzb dzbVar = this.a;
        this.n = dzbVar.a(looper, null);
        bk6 bk6Var = this.f;
        oa2 oa2Var = new oa2(this, vc4Var, (byte) 19);
        if (dzbVar == null) {
            z2 = false;
        }
        nif.q(z2);
        this.f = new bk6(bk6Var.e, looper, looper.getThread(), dzbVar, oa2Var, bk6Var.j);
    }

    @Override
    public final void a(int i, sb7 sb7Var, Exception exc) {
        pk T = T(i, sb7Var);
        V(T, 1024, new fe3(T, exc, (byte) 21));
    }

    @Override
    public final void b(b1d b1dVar) {
        pk U = U();
        V(U, 25, new he3(U, b1dVar));
    }

    @Override
    public final void c(int i) {
        pk Q = Q();
        V(Q, 6, new dr2(Q, i));
    }

    @Override
    public final void g(int i) {
        pk Q = Q();
        V(Q, 8, new fe3(Q, i, (byte) 7));
    }

    @Override
    public final void h(int i) {
        pk U = U();
        V(U, 21, new fe3(U, i, (byte) 25));
    }

    @Override
    public final void i(int i, sb7 sb7Var, k57 k57Var) {
        pk T = T(i, sb7Var);
        V(T, 1004, new oa2((Object) T, (Object) k57Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        pk U = U();
        V(U, 23, new ie3(U, z, (byte) 3));
    }

    @Override
    public final void k(int i, sb7 sb7Var, k57 k57Var) {
        pk T = T(i, sb7Var);
        V(T, 1005, new fe3(T, k57Var, (byte) 29));
    }

    @Override
    public final void l(e10 e10Var) {
        pk U = U();
        V(U, 20, new dr2(U, e10Var, (byte) 24));
    }

    @Override
    public final void m(int i, sb7 sb7Var, c5g c5gVar) {
        pk T = T(i, sb7Var);
        V(T, 1023, new ie3(T, c5gVar, (byte) 7));
    }

    @Override
    public final void n(wkc wkcVar) {
        pk Q = Q();
        V(Q, 19, new ie3(Q, wkcVar, (byte) 2));
    }

    @Override
    public final void o(int i, sb7 sb7Var, int i2) {
        pk T = T(i, sb7Var);
        V(T, 1022, new fe3(T, i2, (byte) 20));
    }

    @Override
    public final void p(boolean z) {
        pk Q = Q();
        V(Q, 3, new fe3(Q, z));
    }

    @Override
    public final void q(int i, boolean z) {
        pk Q = Q();
        V(Q, 5, new fe3(Q, z, i));
    }

    @Override
    public final void r(float f) {
        pk U = U();
        V(U, 22, new ie3(U, f));
    }

    @Override
    public final void s(int i, g57 g57Var) {
        pk Q = Q();
        V(Q, 1, new ie3(Q, g57Var, i));
    }

    @Override
    public final void t(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        pk T = T(i, sb7Var);
        V(T, 1002, new fe3(T, (Object) im6Var, (Object) k57Var, (byte) 18));
    }

    @Override
    public final void u(int i) {
        pk Q = Q();
        V(Q, 4, new fe3(Q, i, (byte) 6));
    }

    @Override
    public final void v(int i, sb7 sb7Var, im6 im6Var, k57 k57Var) {
        pk T = T(i, sb7Var);
        V(T, 1001, new fe3(T, (Object) im6Var, (Object) k57Var, (byte) 22));
    }

    @Override
    public final void w(boolean z) {
        pk Q = Q();
        V(Q, 9, new ie3(Q, z, (byte) 10));
    }

    @Override
    public final void x(int i, sb7 sb7Var, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        pk T = T(i, sb7Var);
        V(T, 1003, new lz2(T, im6Var, k57Var, iOException, z));
    }

    @Override
    public final void y(l83 l83Var) {
        pk Q = Q();
        V(Q, 27, new fe3(Q, l83Var, (byte) 8));
    }

    @Override
    public final void z(int i, sb7 sb7Var) {
        pk T = T(i, sb7Var);
        V(T, 1025, new ie3(T, (byte) 8));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(ov8 ov8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
