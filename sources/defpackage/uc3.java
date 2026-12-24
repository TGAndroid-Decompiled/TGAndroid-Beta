package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class uc3 implements oq8, j77, ou3 {
    public final itb a;
    public final v4c b;
    public final x4c c;
    public final eq d;
    public final SparseArray e;
    public jf6 f;
    public o94 h;
    public ktb n;
    public boolean r;

    public uc3(itb itbVar) {
        itbVar.getClass();
        this.a = itbVar;
        this.f = new jf6(spc.z().getThread());
        v4c v4cVar = new v4c();
        this.b = v4cVar;
        this.c = new x4c();
        ?? obj = new Object();
        obj.a = v4cVar;
        jv5 jv5Var = lv5.b;
        obj.b = gk9.e;
        obj.c = lk9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, pq8 pq8Var, pq8 pq8Var2) {
        if (i == 1) {
            this.r = false;
        }
        o94 o94Var = this.h;
        o94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(o94Var, (lv5) eqVar.b, (f77) eqVar.e, (v4c) eqVar.a);
        ok Q = Q();
        V(Q, 11, new rc3(Q, i, pq8Var, pq8Var2));
    }

    @Override
    public final void B(x07 x07Var) {
        ok Q = Q();
        V(Q, 14, new qc3(Q, x07Var, (byte) 11));
    }

    @Override
    public final void C(x07 x07Var) {
        ok Q = Q();
        V(Q, 15, new tc3(Q, x07Var, (byte) 5));
    }

    @Override
    public final void D(y4c y4cVar, int i) {
        o94 o94Var = this.h;
        o94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(o94Var, (lv5) eqVar.b, (f77) eqVar.e, (v4c) eqVar.a);
        eqVar.s(o94Var.y0());
        ok Q = Q();
        V(Q, 0, new tc3(Q, i));
    }

    @Override
    public final void E(a94 a94Var) {
        ok Q;
        f77 f77Var;
        if ((a94Var instanceof a94) && (f77Var = a94Var.r) != null) {
            Q = R(f77Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new vw2(Q, a94Var, (byte) 26));
    }

    @Override
    public final void F(a94 a94Var) {
        ok Q;
        f77 f77Var;
        if ((a94Var instanceof a94) && (f77Var = a94Var.r) != null) {
            Q = R(f77Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new uv2(Q, a94Var, (byte) 15));
    }

    @Override
    public final void G(gk9 gk9Var) {
        ok Q = Q();
        V(Q, 27, new qc3(Q, gk9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new vw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, f77 f77Var) {
        ok T = T(i, f77Var);
        V(T, 1027, new qc3(T, (byte) 26));
    }

    @Override
    public final void J(bq8 bq8Var) {
        ok Q = Q();
        V(Q, 12, new vw2(Q, bq8Var, (byte) 17));
    }

    @Override
    public final void K(mq8 mq8Var) {
        ok Q = Q();
        V(Q, 13, new tc3(Q, mq8Var, (byte) 8));
    }

    @Override
    public final void L(pn7 pn7Var) {
        ok Q = Q();
        V(Q, 28, new vw2(Q, pn7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new qc3(U, i, i2));
    }

    @Override
    public final void N(int i, f77 f77Var, bm2 bm2Var) {
        ok T = T(i, f77Var);
        V(T, 1023, new tc3(T, bm2Var, (byte) 3));
    }

    @Override
    public final void O(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, int i2) {
        ok T = T(i, f77Var);
        V(T, 1000, new qc3(T, qh6Var, t07Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new vw2(Q, z));
    }

    public final ok Q() {
        return R((f77) this.d.d);
    }

    public final ok R(f77 f77Var) {
        y4c y4cVar;
        this.h.getClass();
        if (f77Var == null) {
            y4cVar = null;
        } else {
            y4cVar = (y4c) ((lk9) this.d.c).get(f77Var);
        }
        if (f77Var != null && y4cVar != null) {
            return S(y4cVar, y4cVar.g(f77Var.a, this.b).c, f77Var);
        }
        int l0 = this.h.l0();
        y4c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = y4c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(y4c y4cVar, int i, f77 f77Var) {
        f77 f77Var2;
        boolean z;
        if (y4cVar.p()) {
            f77Var2 = null;
        } else {
            f77Var2 = f77Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (y4cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (f77Var2 != null && f77Var2.c()) {
            if (z && this.h.k0() == f77Var2.b && this.h.L() == f77Var2.c) {
                j = this.h.k();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!y4cVar.p()) {
            j = spc.i0(y4cVar.m(i, this.c, 0L).k);
        }
        return new ok(elapsedRealtime, y4cVar, i, f77Var2, j, this.h.y0(), this.h.l0(), (f77) this.d.d, this.h.k(), this.h.o());
    }

    public final ok T(int i, f77 f77Var) {
        this.h.getClass();
        if (f77Var != null) {
            if (((y4c) ((lk9) this.d.c).get(f77Var)) != null) {
                return R(f77Var);
            }
            return S(y4c.a, i, f77Var);
        }
        y4c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = y4c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((f77) this.d.f);
    }

    public final void V(ok okVar, int i, gf6 gf6Var) {
        this.e.put(i, okVar);
        this.f.e(i, gf6Var);
    }

    public final void W(o94 o94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((lv5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        vaf.p(z);
        this.h = o94Var;
        this.n = this.a.a(looper, null);
        jf6 jf6Var = this.f;
        g92 g92Var = new g92(this, o94Var, (byte) 19);
        itb itbVar = this.a;
        if (itbVar == null) {
            z2 = false;
        }
        vaf.p(z2);
        this.f = new jf6(jf6Var.d, looper, looper.getThread(), itbVar, g92Var, jf6Var.i);
    }

    @Override
    public final void a(int i, f77 f77Var, Exception exc) {
        ok T = T(i, f77Var);
        V(T, 1024, new qc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(buc bucVar) {
        ok U = U();
        V(U, 25, new sc3(U, bucVar));
    }

    @Override
    public final void c(int i) {
        ok Q = Q();
        V(Q, 6, new vw2(Q, i));
    }

    @Override
    public final void f(int i) {
        ok U = U();
        V(U, 21, new qc3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        ok Q = Q();
        V(Q, 8, new qc3(Q, i, (byte) 3));
    }

    @Override
    public final void h(boolean z) {
        ok U = U();
        V(U, 23, new qc3(U, z, (byte) 29));
    }

    @Override
    public final void j(int i, f77 f77Var, t07 t07Var) {
        ok T = T(i, f77Var);
        V(T, 1004, new g92((Object) T, (Object) t07Var, (byte) 20));
    }

    @Override
    public final void k(int i, f77 f77Var, t07 t07Var) {
        ok T = T(i, f77Var);
        V(T, 1005, new qc3(T, t07Var, (byte) 25));
    }

    @Override
    public final void l(z00 z00Var) {
        ok U = U();
        V(U, 20, new vw2(U, z00Var, (byte) 20));
    }

    @Override
    public final void m(bfc bfcVar) {
        ok Q = Q();
        V(Q, 19, new qc3(Q, bfcVar, (byte) 28));
    }

    @Override
    public final void n(int i, f77 f77Var, int i2) {
        ok T = T(i, f77Var);
        V(T, 1022, new qc3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        ok Q = Q();
        V(Q, 3, new qc3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        ok Q = Q();
        V(Q, 5, new vw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        ok U = U();
        V(U, 22, new tc3(U, f));
    }

    @Override
    public final void r(int i, p07 p07Var) {
        ok Q = Q();
        V(Q, 1, new tc3(Q, p07Var, i));
    }

    @Override
    public final void s(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        ok T = T(i, f77Var);
        V(T, 1002, new qc3(T, (Object) qh6Var, (Object) t07Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new qc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        ok T = T(i, f77Var);
        V(T, 1001, new qc3(T, (Object) qh6Var, (Object) t07Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new tc3(Q, z));
    }

    @Override
    public final void w(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        ok T = T(i, f77Var);
        V(T, 1003, new uv2(T, qh6Var, t07Var, iOException, z));
    }

    @Override
    public final void x(d73 d73Var) {
        ok Q = Q();
        V(Q, 27, new qc3(Q, d73Var, (byte) 4));
    }

    @Override
    public final void y(int i, f77 f77Var) {
        ok T = T(i, f77Var);
        V(T, 1025, new tc3(T));
    }

    @Override
    public final void z(dfc dfcVar) {
        ok Q = Q();
        V(Q, 2, new vw2(Q, dfcVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(nq8 nq8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void i(int i) {
    }
}
