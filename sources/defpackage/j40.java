package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements co8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, do8 do8Var, do8 do8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(gz6 gz6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(gz6 gz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(o0c o0cVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(n84 n84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(n84 n84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p40) obj).g(n84Var);
                return;
            case 1:
                fx9 fx9Var = (fx9) obj;
                qv9 qv9Var = fx9Var.m;
                qv9Var.b("preview player error: code=" + n84Var.a);
                fx9Var.h(n84Var);
                return;
            case 2:
                mf4.e("[RtmpStream] player error", n84Var);
                pz9 pz9Var = (pz9) obj;
                pz9Var.j.clear();
                b94 b94Var = pz9Var.f;
                if (b94Var != null) {
                    b94Var.t();
                    pz9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(mh9 mh9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            default:
                doc docVar = (doc) this.b;
                if (!docVar.I && i == 3) {
                    docVar.I = true;
                    if (docVar.H && docVar.J) {
                        docVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(pn8 pn8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(ao8 ao8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(xl7 xl7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p40 p40Var = (p40) obj;
                h40 h40Var = p40Var.E;
                Handler handler = p40Var.i;
                if (p40Var.u != z) {
                    p40Var.u = z;
                    handler.removeCallbacks(h40Var);
                    if (z) {
                        handler.post(h40Var);
                    }
                    p40Var.f.getClass();
                    p40Var.m();
                    return;
                }
                return;
            case 1:
                fx9 fx9Var = (fx9) obj;
                if (fx9Var.b0 == 5) {
                    fx9Var.z(z);
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void b(zoc zocVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                oz9 oz9Var = ((pz9) this.b).g;
                if (oz9Var != null && (i = zocVar.a) > 0 && (i2 = zocVar.b) > 0) {
                    oz9Var.a(i, i2);
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
    }

    @Override
    public final void e(bo8 bo8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                ya0 ya0Var = (ya0) this.b;
                ((imb) ya0Var.g).a();
                ((jmb) ya0Var.h).a();
                ((kmb) ya0Var.i).a();
                ((lmb) ya0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        byte b = this.a;
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(y00 y00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(oac oacVar) {
        byte b = this.a;
    }

    @Override
    public final void o(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                fx9 fx9Var = (fx9) this.b;
                if (fx9Var.b0 == 5) {
                    ((r) fx9Var.d.b).o();
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void p(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void q(float f) {
        byte b = this.a;
    }

    @Override
    public final void r(int i, yy6 yy6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        b94 b94Var;
        b94 b94Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                p40 p40Var = (p40) obj;
                if (i == 4 && p40Var.G == 5 && (b94Var = p40Var.A) != null) {
                    b94Var.k1(p40Var.r);
                    p40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                fx9 fx9Var = (fx9) obj;
                fx9Var.m.b("preview playback state=" + i);
                if (fx9Var.b0 == 5 && i == 4 && (b94Var2 = fx9Var.X) != null) {
                    b94Var2.k1(fx9Var.L);
                    fx9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                pz9 pz9Var = (pz9) obj;
                if (i == 4) {
                    z = true;
                }
                pz9Var.l = z;
                if (pz9Var.f != null) {
                    StringBuilder sb = new StringBuilder("player state ");
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str = String.valueOf(i);
                                } else {
                                    str = "ended";
                                }
                            } else {
                                str = "ready";
                            }
                        } else {
                            str = "buffering";
                        }
                    } else {
                        str = "idle";
                    }
                    sb.append(str);
                    sb.append(" at item ");
                    sb.append(pz9Var.f.l0());
                    sb.append("/");
                    sb.append(pz9Var.j.size());
                    sb.append(" +");
                    sb.append(pz9Var.f.k());
                    sb.append(" ms");
                    pz9Var.a(sb.toString());
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void x(w63 w63Var) {
        byte b = this.a;
    }

    @Override
    public final void z(rac racVar) {
        byte b = this.a;
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void A0(gz6 gz6Var) {
    }

    private final void B0(gz6 gz6Var) {
    }

    private final void C0(gz6 gz6Var) {
    }

    private final void D0(gz6 gz6Var) {
    }

    private final void E0(gz6 gz6Var) {
    }

    private final void F0(xl7 xl7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(xl7 xl7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(xl7 xl7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(xl7 xl7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(xl7 xl7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N(int i) {
    }

    private final void N1(boolean z) {
    }

    private final void O(ao8 ao8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(pn8 pn8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(ao8 ao8Var) {
    }

    private final void Q0(pn8 pn8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(ao8 ao8Var) {
    }

    private final void R0(pn8 pn8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(ao8 ao8Var) {
    }

    private final void S0(pn8 pn8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(ao8 ao8Var) {
    }

    private final void T0(pn8 pn8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(w63 w63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(mh9 mh9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(w63 w63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(mh9 mh9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(w63 w63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(mh9 mh9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(y00 y00Var) {
    }

    private final void a0(w63 w63Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(mh9 mh9Var) {
    }

    private final void b1(n84 n84Var) {
    }

    private final void c0(w63 w63Var) {
    }

    private final void c1(n84 n84Var) {
    }

    private final void d0(mh9 mh9Var) {
    }

    private final void d1(n84 n84Var) {
    }

    private final void e0(bo8 bo8Var) {
    }

    private final void e1(n84 n84Var) {
    }

    private final void e2(oac oacVar) {
    }

    private final void f0(bo8 bo8Var) {
    }

    private final void f1(n84 n84Var) {
    }

    private final void f2(oac oacVar) {
    }

    private final void g0(bo8 bo8Var) {
    }

    private final void g1(n84 n84Var) {
    }

    private final void g2(oac oacVar) {
    }

    private final void h0(bo8 bo8Var) {
    }

    private final void h1(n84 n84Var) {
    }

    private final void h2(oac oacVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(oac oacVar) {
    }

    private final void j(y00 y00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(rac racVar) {
    }

    private final void k(y00 y00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(rac racVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(rac racVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(gz6 gz6Var) {
    }

    private final void m2(rac racVar) {
    }

    private final void n(y00 y00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(gz6 gz6Var) {
    }

    private final void n2(rac racVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(gz6 gz6Var) {
    }

    private final void o2(zoc zocVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(gz6 gz6Var) {
    }

    private final void p2(zoc zocVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(gz6 gz6Var) {
    }

    private final void q2(zoc zocVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(zoc zocVar) {
    }

    private final void s(y00 y00Var) {
    }

    private final void s0(boolean z) {
    }

    private final void s2(float f) {
    }

    private final void t0(boolean z) {
    }

    private final void t1(int i) {
    }

    private final void t2(float f) {
    }

    private final void u(int i) {
    }

    private final void u0(boolean z) {
    }

    private final void u2(float f) {
    }

    private final void v1(int i) {
    }

    private final void v2(float f) {
    }

    private final void w(int i) {
    }

    private final void w2(float f) {
    }

    private final void x1(int i) {
    }

    private final void y(int i) {
    }

    private final void z1(int i) {
    }

    private final void K0(int i, boolean z) {
    }

    private final void L0(int i, boolean z) {
    }

    private final void M0(int i, boolean z) {
    }

    private final void N0(int i, boolean z) {
    }

    private final void O0(int i, boolean z) {
    }

    private final void U1(int i, int i2) {
    }

    private final void V1(int i, int i2) {
    }

    private final void W1(int i, int i2) {
    }

    private final void X1(int i, int i2) {
    }

    private final void Y1(int i, int i2) {
    }

    private final void Z1(o0c o0cVar, int i) {
    }

    private final void a2(o0c o0cVar, int i) {
    }

    private final void b2(o0c o0cVar, int i) {
    }

    private final void c2(o0c o0cVar, int i) {
    }

    private final void d2(o0c o0cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, yy6 yy6Var) {
    }

    private final void w0(int i, yy6 yy6Var) {
    }

    private final void x0(int i, yy6 yy6Var) {
    }

    private final void y0(int i, yy6 yy6Var) {
    }

    private final void z0(int i, yy6 yy6Var) {
    }

    private final void A1(int i, do8 do8Var, do8 do8Var2) {
    }

    private final void s1(int i, do8 do8Var, do8 do8Var2) {
    }

    private final void u1(int i, do8 do8Var, do8 do8Var2) {
    }

    private final void w1(int i, do8 do8Var, do8 do8Var2) {
    }

    private final void y1(int i, do8 do8Var, do8 do8Var2) {
    }
}
