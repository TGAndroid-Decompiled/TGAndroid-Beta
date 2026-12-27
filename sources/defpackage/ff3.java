package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class ff3 implements xw8, bd7, dy3 {
    public final y0c a;
    public final xvd b;
    public final zvd c;
    public final dr d;
    public final SparseArray e;
    public el6 f;
    public td4 h;
    public a1c n;
    public boolean r;

    public ff3(y0c y0cVar) {
        y0cVar.getClass();
        this.a = y0cVar;
        this.f = new el6(ghe.B());
        xvd xvdVar = new xvd();
        this.b = xvdVar;
        this.c = new zvd();
        ?? obj = new Object();
        obj.a = xvdVar;
        vv4 vv4Var = t06.b;
        obj.b = tq9.e;
        obj.c = yq9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(g6e g6eVar) {
        nl Q = Q();
        V(Q, 2, new bf3(Q, g6eVar, (byte) 1));
    }

    @Override
    public final void B(int i, yw8 yw8Var, yw8 yw8Var2) {
        if (i == 1) {
            this.r = false;
        }
        td4 td4Var = this.h;
        td4Var.getClass();
        dr drVar = this.d;
        drVar.d = dr.e(td4Var, (t06) drVar.b, (xc7) drVar.e, (xvd) drVar.a);
        nl Q = Q();
        V(Q, 11, new cf3(Q, i, yw8Var, yw8Var2));
    }

    @Override
    public final void C(t67 t67Var) {
        nl Q = Q();
        V(Q, 14, new bf3(Q, t67Var, (byte) 15));
    }

    @Override
    public final void D(t67 t67Var) {
        nl Q = Q();
        V(Q, 15, new ef3(Q, t67Var, (byte) 9));
    }

    @Override
    public final void E(awd awdVar, int i) {
        td4 td4Var = this.h;
        td4Var.getClass();
        dr drVar = this.d;
        drVar.d = dr.e(td4Var, (t06) drVar.b, (xc7) drVar.e, (xvd) drVar.a);
        drVar.s(td4Var.y0());
        nl Q = Q();
        V(Q, 0, new ef3(Q, i));
    }

    @Override
    public final void F(cd4 cd4Var) {
        nl Q;
        xc7 xc7Var;
        if ((cd4Var instanceof cd4) && (xc7Var = cd4Var.r) != null) {
            Q = R(xc7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new bf3(Q, cd4Var, (byte) 0));
    }

    @Override
    public final void G(cd4 cd4Var) {
        nl Q;
        xc7 xc7Var;
        if ((cd4Var instanceof cd4) && (xc7Var = cd4Var.r) != null) {
            Q = R(xc7Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new oq2(Q, cd4Var, (byte) 16));
    }

    @Override
    public final void H(tq9 tq9Var) {
        nl Q = Q();
        V(Q, 27, new bf3(Q, tq9Var, (byte) 4));
    }

    @Override
    public final void I(int i, boolean z) {
        nl Q = Q();
        V(Q, -1, new yr2(Q, z, i));
    }

    @Override
    public final void J(int i, xc7 xc7Var) {
        nl T = T(i, xc7Var);
        V(T, 1027, new ef3(T, (byte) 0));
    }

    @Override
    public final void K(jw8 jw8Var) {
        nl Q = Q();
        V(Q, 12, new yr2(Q, jw8Var, (byte) 21));
    }

    @Override
    public final void L(vw8 vw8Var) {
        nl Q = Q();
        V(Q, 13, new ef3(Q, vw8Var, (byte) 12));
    }

    @Override
    public final void M(mt7 mt7Var) {
        nl Q = Q();
        V(Q, 28, new yr2(Q, mt7Var, (byte) 25));
    }

    @Override
    public final void N(int i, int i2) {
        nl U = U();
        V(U, 24, new bf3(U, i, i2));
    }

    @Override
    public final void O(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, int i2) {
        nl T = T(i, xc7Var);
        V(T, 1000, new bf3(T, kn6Var, p67Var, i2));
    }

    @Override
    public final void P(boolean z) {
        nl Q = Q();
        V(Q, 7, new yr2(Q, z));
    }

    public final nl Q() {
        return R((xc7) this.d.d);
    }

    public final nl R(xc7 xc7Var) {
        awd awdVar;
        this.h.getClass();
        if (xc7Var == null) {
            awdVar = null;
        } else {
            awdVar = (awd) ((yq9) this.d.c).get(xc7Var);
        }
        if (xc7Var != null && awdVar != null) {
            return S(awdVar, awdVar.g(xc7Var.a, this.b).c, xc7Var);
        }
        int l0 = this.h.l0();
        awd y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = awd.a;
        }
        return S(y0, l0, null);
    }

    public final nl S(awd awdVar, int i, xc7 xc7Var) {
        xc7 xc7Var2;
        boolean z;
        if (awdVar.p()) {
            xc7Var2 = null;
        } else {
            xc7Var2 = xc7Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (awdVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (xc7Var2 != null && xc7Var2.c()) {
            if (z && this.h.k0() == xc7Var2.b && this.h.L() == xc7Var2.c) {
                j = this.h.j();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!awdVar.p()) {
            j = ghe.n0(awdVar.m(i, this.c, 0L).k);
        }
        return new nl(elapsedRealtime, awdVar, i, xc7Var2, j, this.h.y0(), this.h.l0(), (xc7) this.d.d, this.h.j(), this.h.o());
    }

    public final nl T(int i, xc7 xc7Var) {
        this.h.getClass();
        if (xc7Var != null) {
            if (((awd) ((yq9) this.d.c).get(xc7Var)) != null) {
                return R(xc7Var);
            }
            return S(awd.a, i, xc7Var);
        }
        awd y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = awd.a;
        }
        return S(y0, i, null);
    }

    public final nl U() {
        return R((xc7) this.d.f);
    }

    public final void V(nl nlVar, int i, bl6 bl6Var) {
        this.e.put(i, nlVar);
        this.f.e(i, bl6Var);
    }

    public final void W(td4 td4Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((t06) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        this.h = td4Var;
        y0c y0cVar = this.a;
        this.n = y0cVar.a(looper, null);
        el6 el6Var = this.f;
        eb2 eb2Var = new eb2(this, td4Var, (byte) 19);
        if (y0cVar == null) {
            z2 = false;
        }
        i4h.q(z2);
        this.f = new el6(el6Var.e, looper, looper.getThread(), y0cVar, eb2Var, el6Var.j);
    }

    @Override
    public final void a(int i, xc7 xc7Var, Exception exc) {
        nl T = T(i, xc7Var);
        V(T, 1024, new bf3(T, exc, (byte) 21));
    }

    @Override
    public final void b(rme rmeVar) {
        nl U = U();
        V(U, 25, new df3(U, rmeVar));
    }

    @Override
    public final void c(int i) {
        nl Q = Q();
        V(Q, 6, new yr2(Q, i));
    }

    @Override
    public final void g(int i) {
        nl Q = Q();
        V(Q, 8, new bf3(Q, i, (byte) 7));
    }

    @Override
    public final void h(int i) {
        nl U = U();
        V(U, 21, new bf3(U, i, (byte) 25));
    }

    @Override
    public final void i(int i, xc7 xc7Var, p67 p67Var) {
        nl T = T(i, xc7Var);
        V(T, 1004, new eb2((Object) T, (Object) p67Var, (byte) 20));
    }

    @Override
    public final void j(int i, xc7 xc7Var, p67 p67Var) {
        nl T = T(i, xc7Var);
        V(T, 1005, new bf3(T, p67Var, (byte) 29));
    }

    @Override
    public final void k(boolean z) {
        nl U = U();
        V(U, 23, new ef3(U, z, (byte) 3));
    }

    @Override
    public final void l(c20 c20Var) {
        nl U = U();
        V(U, 20, new yr2(U, c20Var, (byte) 24));
    }

    @Override
    public final void m(int i, xc7 xc7Var, vqh vqhVar) {
        nl T = T(i, xc7Var);
        V(T, 1023, new ef3(T, vqhVar, (byte) 7));
    }

    @Override
    public final void n(e6e e6eVar) {
        nl Q = Q();
        V(Q, 19, new ef3(Q, e6eVar, (byte) 2));
    }

    @Override
    public final void o(int i, xc7 xc7Var, int i2) {
        nl T = T(i, xc7Var);
        V(T, 1022, new bf3(T, i2, (byte) 20));
    }

    @Override
    public final void p(boolean z) {
        nl Q = Q();
        V(Q, 3, new bf3(Q, z));
    }

    @Override
    public final void q(int i, boolean z) {
        nl Q = Q();
        V(Q, 5, new bf3(Q, z, i));
    }

    @Override
    public final void r(float f) {
        nl U = U();
        V(U, 22, new ef3(U, f));
    }

    @Override
    public final void s(int i, l67 l67Var) {
        nl Q = Q();
        V(Q, 1, new ef3(Q, l67Var, i));
    }

    @Override
    public final void t(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        nl T = T(i, xc7Var);
        V(T, 1002, new bf3(T, (Object) kn6Var, (Object) p67Var, (byte) 18));
    }

    @Override
    public final void u(int i) {
        nl Q = Q();
        V(Q, 4, new bf3(Q, i, (byte) 6));
    }

    @Override
    public final void v(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        nl T = T(i, xc7Var);
        V(T, 1001, new bf3(T, (Object) kn6Var, (Object) p67Var, (byte) 22));
    }

    @Override
    public final void w(boolean z) {
        nl Q = Q();
        V(Q, 9, new ef3(Q, z, (byte) 10));
    }

    @Override
    public final void x(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        nl T = T(i, xc7Var);
        V(T, 1003, new oq2(T, kn6Var, p67Var, iOException, z));
    }

    @Override
    public final void y(g93 g93Var) {
        nl Q = Q();
        V(Q, 27, new bf3(Q, g93Var, (byte) 8));
    }

    @Override
    public final void z(int i, xc7 xc7Var) {
        nl T = T(i, xc7Var);
        V(T, 1025, new ef3(T, (byte) 8));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(ww8 ww8Var) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }
}
