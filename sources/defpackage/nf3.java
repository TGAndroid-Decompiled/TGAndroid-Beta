package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class nf3 implements cx8, jd7, jy3 {
    public final f1c a;
    public final tcc b;
    public final vcc c;
    public final fr d;
    public final SparseArray e;
    public kl6 f;
    public ae4 h;
    public h1c n;
    public boolean r;

    public nf3(f1c f1cVar) {
        f1cVar.getClass();
        this.a = f1cVar;
        this.f = new kl6(ayc.B());
        tcc tccVar = new tcc();
        this.b = tccVar;
        this.c = new vcc();
        ?? obj = new Object();
        obj.a = tccVar;
        bw4 bw4Var = b16.b;
        obj.b = zq9.e;
        obj.c = er9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(cnc cncVar) {
        pl Q = Q();
        V(Q, 2, new jf3(Q, cncVar, (byte) 1));
    }

    @Override
    public final void B(int i, dx8 dx8Var, dx8 dx8Var2) {
        if (i == 1) {
            this.r = false;
        }
        ae4 ae4Var = this.h;
        ae4Var.getClass();
        fr frVar = this.d;
        frVar.d = fr.e(ae4Var, (b16) frVar.b, (fd7) frVar.e, (tcc) frVar.a);
        pl Q = Q();
        V(Q, 11, new kf3(Q, i, dx8Var, dx8Var2));
    }

    @Override
    public final void C(a77 a77Var) {
        pl Q = Q();
        V(Q, 14, new jf3(Q, a77Var, (byte) 15));
    }

    @Override
    public final void D(a77 a77Var) {
        pl Q = Q();
        V(Q, 15, new mf3(Q, a77Var, (byte) 9));
    }

    @Override
    public final void E(wcc wccVar, int i) {
        ae4 ae4Var = this.h;
        ae4Var.getClass();
        fr frVar = this.d;
        frVar.d = fr.e(ae4Var, (b16) frVar.b, (fd7) frVar.e, (tcc) frVar.a);
        frVar.s(ae4Var.y0());
        pl Q = Q();
        V(Q, 0, new mf3(Q, i));
    }

    @Override
    public final void F(jd4 jd4Var) {
        pl Q;
        fd7 fd7Var;
        if ((jd4Var instanceof jd4) && (fd7Var = jd4Var.r) != null) {
            Q = R(fd7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new jf3(Q, jd4Var, (byte) 0));
    }

    @Override
    public final void G(jd4 jd4Var) {
        pl Q;
        fd7 fd7Var;
        if ((jd4Var instanceof jd4) && (fd7Var = jd4Var.r) != null) {
            Q = R(fd7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new wq2(Q, jd4Var, (byte) 16));
    }

    @Override
    public final void H(zq9 zq9Var) {
        pl Q = Q();
        V(Q, 27, new jf3(Q, zq9Var, (byte) 4));
    }

    @Override
    public final void I(int i, boolean z) {
        pl Q = Q();
        V(Q, -1, new gs2(Q, z, i));
    }

    @Override
    public final void J(int i, fd7 fd7Var) {
        pl T = T(i, fd7Var);
        V(T, 1027, new mf3(T, (byte) 0));
    }

    @Override
    public final void K(ow8 ow8Var) {
        pl Q = Q();
        V(Q, 12, new gs2(Q, ow8Var, (byte) 21));
    }

    @Override
    public final void L(ax8 ax8Var) {
        pl Q = Q();
        V(Q, 13, new mf3(Q, ax8Var, (byte) 12));
    }

    @Override
    public final void M(qt7 qt7Var) {
        pl Q = Q();
        V(Q, 28, new gs2(Q, qt7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        pl U = U();
        V(U, 24, new jf3(U, i, i2));
    }

    @Override
    public final void O(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, int i2) {
        pl T = T(i, fd7Var);
        V(T, 1000, new jf3(T, rn6Var, w67Var, i2));
    }

    @Override
    public final void P(boolean z) {
        pl Q = Q();
        V(Q, 7, new gs2(Q, z));
    }

    public final pl Q() {
        return R((fd7) this.d.d);
    }

    public final pl R(fd7 fd7Var) {
        wcc wccVar;
        this.h.getClass();
        if (fd7Var == null) {
            wccVar = null;
        } else {
            wccVar = (wcc) ((er9) this.d.c).get(fd7Var);
        }
        if (fd7Var != null && wccVar != null) {
            return S(wccVar, wccVar.g(fd7Var.a, this.b).c, fd7Var);
        }
        int l0 = this.h.l0();
        wcc y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = wcc.a;
        }
        return S(y0, l0, null);
    }

    public final pl S(wcc wccVar, int i, fd7 fd7Var) {
        fd7 fd7Var2;
        boolean z;
        if (wccVar.p()) {
            fd7Var2 = null;
        } else {
            fd7Var2 = fd7Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (wccVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (fd7Var2 != null && fd7Var2.c()) {
            if (z && this.h.k0() == fd7Var2.b && this.h.L() == fd7Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!wccVar.p()) {
            j = ayc.n0(wccVar.m(i, this.c, 0L).k);
        }
        return new pl(elapsedRealtime, wccVar, i, fd7Var2, j, this.h.y0(), this.h.l0(), (fd7) this.d.d, this.h.k(), this.h.o());
    }

    public final pl T(int i, fd7 fd7Var) {
        this.h.getClass();
        if (fd7Var != null) {
            if (((wcc) ((er9) this.d.c).get(fd7Var)) != null) {
                return R(fd7Var);
            }
            return S(wcc.a, i, fd7Var);
        }
        wcc y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = wcc.a;
        }
        return S(y0, i, null);
    }

    public final pl U() {
        return R((fd7) this.d.f);
    }

    public final void V(pl plVar, int i, hl6 hl6Var) {
        this.e.put(i, plVar);
        this.f.e(i, hl6Var);
    }

    public final void W(ae4 ae4Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((b16) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        this.h = ae4Var;
        f1c f1cVar = this.a;
        this.n = f1cVar.a(looper, null);
        kl6 kl6Var = this.f;
        lb2 lb2Var = new lb2(this, ae4Var, (byte) 19);
        if (f1cVar == null) {
            z2 = false;
        }
        alf.q(z2);
        this.f = new kl6(kl6Var.e, looper, looper.getThread(), f1cVar, lb2Var, kl6Var.j);
    }

    @Override
    public final void a(int i, fd7 fd7Var, Exception exc) {
        pl T = T(i, fd7Var);
        V(T, 1024, new jf3(T, exc, (byte) 21));
    }

    @Override
    public final void b(l3d l3dVar) {
        pl U = U();
        V(U, 25, new lf3(U, l3dVar));
    }

    @Override
    public final void c(int i) {
        pl Q = Q();
        V(Q, 6, new gs2(Q, i));
    }

    @Override
    public final void g(int i) {
        pl Q = Q();
        V(Q, 8, new jf3(Q, i, (byte) 7));
    }

    @Override
    public final void h(int i) {
        pl U = U();
        V(U, 21, new jf3(U, i, (byte) 25));
    }

    @Override
    public final void i(int i, fd7 fd7Var, w67 w67Var) {
        pl T = T(i, fd7Var);
        V(T, 1004, new lb2((Object) T, (Object) w67Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        pl U = U();
        V(U, 23, new mf3(U, z, (byte) 3));
    }

    @Override
    public final void k(int i, fd7 fd7Var, w67 w67Var) {
        pl T = T(i, fd7Var);
        V(T, 1005, new jf3(T, w67Var, (byte) 29));
    }

    @Override
    public final void l(e20 e20Var) {
        pl U = U();
        V(U, 20, new gs2(U, e20Var, (byte) 24));
    }

    @Override
    public final void m(int i, fd7 fd7Var, o7g o7gVar) {
        pl T = T(i, fd7Var);
        V(T, 1023, new mf3(T, o7gVar, (byte) 7));
    }

    @Override
    public final void n(anc ancVar) {
        pl Q = Q();
        V(Q, 19, new mf3(Q, ancVar, (byte) 2));
    }

    @Override
    public final void o(int i, fd7 fd7Var, int i2) {
        pl T = T(i, fd7Var);
        V(T, 1022, new jf3(T, i2, (byte) 20));
    }

    @Override
    public final void p(boolean z) {
        pl Q = Q();
        V(Q, 3, new jf3(Q, z));
    }

    @Override
    public final void q(int i, boolean z) {
        pl Q = Q();
        V(Q, 5, new jf3(Q, z, i));
    }

    @Override
    public final void r(float f) {
        pl U = U();
        V(U, 22, new mf3(U, f));
    }

    @Override
    public final void s(int i, s67 s67Var) {
        pl Q = Q();
        V(Q, 1, new mf3(Q, s67Var, i));
    }

    @Override
    public final void t(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        pl T = T(i, fd7Var);
        V(T, 1002, new jf3(T, (Object) rn6Var, (Object) w67Var, (byte) 18));
    }

    @Override
    public final void u(int i) {
        pl Q = Q();
        V(Q, 4, new jf3(Q, i, (byte) 6));
    }

    @Override
    public final void v(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        pl T = T(i, fd7Var);
        V(T, 1001, new jf3(T, (Object) rn6Var, (Object) w67Var, (byte) 22));
    }

    @Override
    public final void w(boolean z) {
        pl Q = Q();
        V(Q, 9, new mf3(Q, z, (byte) 10));
    }

    @Override
    public final void x(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        pl T = T(i, fd7Var);
        V(T, 1003, new wq2(T, rn6Var, w67Var, iOException, z));
    }

    @Override
    public final void y(p93 p93Var) {
        pl Q = Q();
        V(Q, 27, new jf3(Q, p93Var, (byte) 8));
    }

    @Override
    public final void z(int i, fd7 fd7Var) {
        pl T = T(i, fd7Var);
        V(T, 1025, new mf3(T, (byte) 8));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(bx8 bx8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
