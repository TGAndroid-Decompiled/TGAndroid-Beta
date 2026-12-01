package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class kb3 implements pk8, d37, vs3 {
    public final xlb a;
    public final zwb b;
    public final bxb c;
    public final dp d;
    public final SparseArray e;
    public ib6 f;
    public z74 h;
    public zlb n;
    public boolean r;

    public kb3(xlb xlbVar) {
        xlbVar.getClass();
        this.a = xlbVar;
        this.f = new ib6(jhc.z().getThread());
        zwb zwbVar = new zwb();
        this.b = zwbVar;
        this.c = new bxb();
        ?? obj = new Object();
        obj.a = zwbVar;
        nr5 nr5Var = pr5.b;
        obj.b = ce9.e;
        obj.c = he9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, qk8 qk8Var, qk8 qk8Var2) {
        if (i == 1) {
            this.r = false;
        }
        z74 z74Var = this.h;
        z74Var.getClass();
        dp dpVar = this.d;
        dpVar.d = dp.e(z74Var, (pr5) dpVar.b, (z27) dpVar.e, (zwb) dpVar.a);
        tj Q = Q();
        V(Q, 11, new hb3(Q, i, qk8Var, qk8Var2));
    }

    @Override
    public final void B(rw6 rw6Var) {
        tj Q = Q();
        V(Q, 14, new gb3(Q, rw6Var, (byte) 11));
    }

    @Override
    public final void C(rw6 rw6Var) {
        tj Q = Q();
        V(Q, 15, new jb3(Q, rw6Var, (byte) 5));
    }

    @Override
    public final void D(cxb cxbVar, int i) {
        z74 z74Var = this.h;
        z74Var.getClass();
        dp dpVar = this.d;
        dpVar.d = dp.e(z74Var, (pr5) dpVar.b, (z27) dpVar.e, (zwb) dpVar.a);
        dpVar.s(z74Var.y0());
        tj Q = Q();
        V(Q, 0, new jb3(Q, i));
    }

    @Override
    public final void E(l74 l74Var) {
        tj Q;
        z27 z27Var;
        if ((l74Var instanceof l74) && (z27Var = l74Var.r) != null) {
            Q = R(z27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new kv2(Q, l74Var, (byte) 26));
    }

    @Override
    public final void F(l74 l74Var) {
        tj Q;
        z27 z27Var;
        if ((l74Var instanceof l74) && (z27Var = l74Var.r) != null) {
            Q = R(z27Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ku2(Q, l74Var, (byte) 15));
    }

    @Override
    public final void G(ce9 ce9Var) {
        tj Q = Q();
        V(Q, 27, new gb3(Q, ce9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        tj Q = Q();
        V(Q, -1, new kv2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, z27 z27Var) {
        tj T = T(i, z27Var);
        V(T, 1027, new gb3(T, (byte) 26));
    }

    @Override
    public final void J(ck8 ck8Var) {
        tj Q = Q();
        V(Q, 12, new kv2(Q, ck8Var, (byte) 17));
    }

    @Override
    public final void K(nk8 nk8Var) {
        tj Q = Q();
        V(Q, 13, new jb3(Q, nk8Var, (byte) 8));
    }

    @Override
    public final void L(gj7 gj7Var) {
        tj Q = Q();
        V(Q, 28, new kv2(Q, gj7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        tj U = U();
        V(U, 24, new gb3(U, i, i2));
    }

    @Override
    public final void N(int i, z27 z27Var, tk2 tk2Var) {
        tj T = T(i, z27Var);
        V(T, 1023, new jb3(T, tk2Var, (byte) 3));
    }

    @Override
    public final void O(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, int i2) {
        tj T = T(i, z27Var);
        V(T, 1000, new gb3(T, pd6Var, nw6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        tj Q = Q();
        V(Q, 7, new kv2(Q, z));
    }

    public final tj Q() {
        return R((z27) this.d.d);
    }

    public final tj R(z27 z27Var) {
        cxb cxbVar;
        this.h.getClass();
        if (z27Var == null) {
            cxbVar = null;
        } else {
            cxbVar = (cxb) ((he9) this.d.c).get(z27Var);
        }
        if (z27Var != null && cxbVar != null) {
            return S(cxbVar, cxbVar.g(z27Var.a, this.b).c, z27Var);
        }
        int l0 = this.h.l0();
        cxb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = cxb.a;
        }
        return S(y0, l0, null);
    }

    public final tj S(cxb cxbVar, int i, z27 z27Var) {
        z27 z27Var2;
        boolean z;
        if (cxbVar.p()) {
            z27Var2 = null;
        } else {
            z27Var2 = z27Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (cxbVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (z27Var2 != null && z27Var2.c()) {
            if (z && this.h.k0() == z27Var2.b && this.h.L() == z27Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!cxbVar.p()) {
            j = jhc.i0(cxbVar.m(i, this.c, 0L).k);
        }
        return new tj(elapsedRealtime, cxbVar, i, z27Var2, j, this.h.y0(), this.h.l0(), (z27) this.d.d, this.h.k(), this.h.o());
    }

    public final tj T(int i, z27 z27Var) {
        this.h.getClass();
        if (z27Var != null) {
            if (((cxb) ((he9) this.d.c).get(z27Var)) != null) {
                return R(z27Var);
            }
            return S(cxb.a, i, z27Var);
        }
        cxb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = cxb.a;
        }
        return S(y0, i, null);
    }

    public final tj U() {
        return R((z27) this.d.f);
    }

    public final void V(tj tjVar, int i, fb6 fb6Var) {
        this.e.put(i, tjVar);
        this.f.e(i, fb6Var);
    }

    public final void W(z74 z74Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((pr5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        x1f.p(z);
        this.h = z74Var;
        this.n = this.a.a(looper, null);
        ib6 ib6Var = this.f;
        r82 r82Var = new r82(this, z74Var, (byte) 19);
        xlb xlbVar = this.a;
        if (xlbVar == null) {
            z2 = false;
        }
        x1f.p(z2);
        this.f = new ib6(ib6Var.d, looper, looper.getThread(), xlbVar, r82Var, ib6Var.i);
    }

    @Override
    public final void a(klc klcVar) {
        tj U = U();
        V(U, 25, new ib3(U, klcVar));
    }

    @Override
    public final void b(int i) {
        tj Q = Q();
        V(Q, 6, new kv2(Q, i));
    }

    @Override
    public final void f(int i) {
        tj U = U();
        V(U, 21, new gb3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        tj Q = Q();
        V(Q, 8, new gb3(Q, i, (byte) 3));
    }

    @Override
    public final void h(int i, z27 z27Var, Exception exc) {
        tj T = T(i, z27Var);
        V(T, 1024, new gb3(T, exc, (byte) 17));
    }

    @Override
    public final void i(boolean z) {
        tj U = U();
        V(U, 23, new gb3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, z27 z27Var, nw6 nw6Var) {
        tj T = T(i, z27Var);
        V(T, 1004, new r82((Object) T, (Object) nw6Var, (byte) 20));
    }

    @Override
    public final void k(int i, z27 z27Var, nw6 nw6Var) {
        tj T = T(i, z27Var);
        V(T, 1005, new gb3(T, nw6Var, (byte) 25));
    }

    @Override
    public final void l(a00 a00Var) {
        tj U = U();
        V(U, 20, new kv2(U, a00Var, (byte) 20));
    }

    @Override
    public final void m(f7c f7cVar) {
        tj Q = Q();
        V(Q, 19, new gb3(Q, f7cVar, (byte) 28));
    }

    @Override
    public final void n(int i, z27 z27Var, int i2) {
        tj T = T(i, z27Var);
        V(T, 1022, new gb3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        tj Q = Q();
        V(Q, 3, new gb3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        tj Q = Q();
        V(Q, 5, new kv2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        tj U = U();
        V(U, 22, new jb3(U, f));
    }

    @Override
    public final void r(int i, jw6 jw6Var) {
        tj Q = Q();
        V(Q, 1, new jb3(Q, jw6Var, i));
    }

    @Override
    public final void s(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        tj T = T(i, z27Var);
        V(T, 1002, new gb3(T, (Object) pd6Var, (Object) nw6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        tj Q = Q();
        V(Q, 4, new gb3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        tj T = T(i, z27Var);
        V(T, 1001, new gb3(T, (Object) pd6Var, (Object) nw6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        tj Q = Q();
        V(Q, 9, new jb3(Q, z));
    }

    @Override
    public final void w(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, IOException iOException, boolean z) {
        tj T = T(i, z27Var);
        V(T, 1003, new ku2(T, pd6Var, nw6Var, iOException, z));
    }

    @Override
    public final void x(t53 t53Var) {
        tj Q = Q();
        V(Q, 27, new gb3(Q, t53Var, (byte) 4));
    }

    @Override
    public final void y(int i, z27 z27Var) {
        tj T = T(i, z27Var);
        V(T, 1025, new jb3(T));
    }

    @Override
    public final void z(i7c i7cVar) {
        tj Q = Q();
        V(Q, 2, new kv2(Q, i7cVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c(ok8 ok8Var) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(int i) {
    }
}
