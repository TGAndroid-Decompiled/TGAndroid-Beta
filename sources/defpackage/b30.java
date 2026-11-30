package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class b30 implements lj8 {
    public final byte a;
    public final Object b;

    public b30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, mj8 mj8Var, mj8 mj8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(tv6 tv6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(tv6 tv6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(xvb xvbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(p64 p64Var) {
        byte b = this.a;
    }

    @Override
    public final void F(p64 p64Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h30) obj).g(p64Var);
                return;
            case 1:
                at9 at9Var = (at9) obj;
                kr9 kr9Var = at9Var.m;
                kr9Var.b("preview player error: code=" + p64Var.a);
                at9Var.h(p64Var);
                return;
            case 2:
                ed4.e("[RtmpStream] player error", p64Var);
                jv9 jv9Var = (jv9) obj;
                jv9Var.j.clear();
                d74 d74Var = jv9Var.f;
                if (d74Var != null) {
                    d74Var.t();
                    jv9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(yc9 yc9Var) {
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
                jjc jjcVar = (jjc) this.b;
                if (!jjcVar.I && i == 3) {
                    jjcVar.I = true;
                    if (jjcVar.H && jjcVar.J) {
                        jjcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(yi8 yi8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(jj8 jj8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(fi7 fi7Var) {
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
                h30 h30Var = (h30) obj;
                y20 y20Var = h30Var.E;
                Handler handler = h30Var.i;
                if (h30Var.u != z) {
                    h30Var.u = z;
                    handler.removeCallbacks(y20Var);
                    if (z) {
                        handler.post(y20Var);
                    }
                    h30Var.f.getClass();
                    h30Var.m();
                    return;
                }
                return;
            case 1:
                at9 at9Var = (at9) obj;
                if (at9Var.b0 == 5) {
                    at9Var.z(z);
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
    public final void a(fkc fkcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                iv9 iv9Var = ((jv9) this.b).g;
                if (iv9Var != null && (i = fkcVar.a) > 0 && (i2 = fkcVar.b) > 0) {
                    iv9Var.a(i, i2);
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
    }

    @Override
    public final void c(kj8 kj8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                q90 q90Var = (q90) this.b;
                ((shb) q90Var.g).a();
                ((thb) q90Var.h).a();
                ((uhb) q90Var.i).a();
                ((vhb) q90Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
    }

    @Override
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void f(int i) {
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
    public final void l(nz nzVar) {
        byte b = this.a;
    }

    @Override
    public final void m(a6c a6cVar) {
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
                at9 at9Var = (at9) this.b;
                if (at9Var.b0 == 5) {
                    ((r) at9Var.d.b).o();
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
    public final void r(int i, lv6 lv6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        d74 d74Var;
        d74 d74Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                h30 h30Var = (h30) obj;
                if (i == 4 && h30Var.G == 5 && (d74Var = h30Var.A) != null) {
                    d74Var.k1(h30Var.r);
                    h30Var.A.V(false);
                    return;
                }
                return;
            case 1:
                at9 at9Var = (at9) obj;
                at9Var.m.b("preview playback state=" + i);
                if (at9Var.b0 == 5 && i == 4 && (d74Var2 = at9Var.X) != null) {
                    d74Var2.k1(at9Var.L);
                    at9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                jv9 jv9Var = (jv9) obj;
                if (i == 4) {
                    z = true;
                }
                jv9Var.l = z;
                if (jv9Var.f != null) {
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
                    sb.append(jv9Var.f.l0());
                    sb.append("/");
                    sb.append(jv9Var.j.size());
                    sb.append(" +");
                    sb.append(jv9Var.f.k());
                    sb.append(" ms");
                    jv9Var.c(sb.toString());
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
    public final void x(y43 y43Var) {
        byte b = this.a;
    }

    @Override
    public final void z(d6c d6cVar) {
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

    private final void A0(tv6 tv6Var) {
    }

    private final void B0(tv6 tv6Var) {
    }

    private final void C0(tv6 tv6Var) {
    }

    private final void D0(tv6 tv6Var) {
    }

    private final void E0(tv6 tv6Var) {
    }

    private final void F0(fi7 fi7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(fi7 fi7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(fi7 fi7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(fi7 fi7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(fi7 fi7Var) {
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

    private final void O(jj8 jj8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(yi8 yi8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(jj8 jj8Var) {
    }

    private final void Q0(yi8 yi8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(jj8 jj8Var) {
    }

    private final void R0(yi8 yi8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(jj8 jj8Var) {
    }

    private final void S0(yi8 yi8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(jj8 jj8Var) {
    }

    private final void T0(yi8 yi8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(y43 y43Var) {
    }

    private final void U0(int i) {
    }

    private final void V(yc9 yc9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(y43 y43Var) {
    }

    private final void W0(int i) {
    }

    private final void X(yc9 yc9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(y43 y43Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(yc9 yc9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(y43 y43Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(yc9 yc9Var) {
    }

    private final void b1(p64 p64Var) {
    }

    private final void c0(y43 y43Var) {
    }

    private final void c1(p64 p64Var) {
    }

    private final void d0(yc9 yc9Var) {
    }

    private final void d1(p64 p64Var) {
    }

    private final void e0(kj8 kj8Var) {
    }

    private final void e1(p64 p64Var) {
    }

    private final void e2(a6c a6cVar) {
    }

    private final void f0(kj8 kj8Var) {
    }

    private final void f1(p64 p64Var) {
    }

    private final void f2(a6c a6cVar) {
    }

    private final void g0(kj8 kj8Var) {
    }

    private final void g1(p64 p64Var) {
    }

    private final void g2(a6c a6cVar) {
    }

    private final void h0(kj8 kj8Var) {
    }

    private final void h1(p64 p64Var) {
    }

    private final void h2(a6c a6cVar) {
    }

    private final void i(nz nzVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(a6c a6cVar) {
    }

    private final void j(nz nzVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(d6c d6cVar) {
    }

    private final void k(nz nzVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(d6c d6cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(d6c d6cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(tv6 tv6Var) {
    }

    private final void m2(d6c d6cVar) {
    }

    private final void n(nz nzVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(tv6 tv6Var) {
    }

    private final void n2(d6c d6cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(tv6 tv6Var) {
    }

    private final void o2(fkc fkcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(tv6 tv6Var) {
    }

    private final void p2(fkc fkcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(tv6 tv6Var) {
    }

    private final void q2(fkc fkcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(fkc fkcVar) {
    }

    private final void s(nz nzVar) {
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

    private final void Z1(xvb xvbVar, int i) {
    }

    private final void a2(xvb xvbVar, int i) {
    }

    private final void b2(xvb xvbVar, int i) {
    }

    private final void c2(xvb xvbVar, int i) {
    }

    private final void d2(xvb xvbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, lv6 lv6Var) {
    }

    private final void w0(int i, lv6 lv6Var) {
    }

    private final void x0(int i, lv6 lv6Var) {
    }

    private final void y0(int i, lv6 lv6Var) {
    }

    private final void z0(int i, lv6 lv6Var) {
    }

    private final void A1(int i, mj8 mj8Var, mj8 mj8Var2) {
    }

    private final void s1(int i, mj8 mj8Var, mj8 mj8Var2) {
    }

    private final void u1(int i, mj8 mj8Var, mj8 mj8Var2) {
    }

    private final void w1(int i, mj8 mj8Var, mj8 mj8Var2) {
    }

    private final void y1(int i, mj8 mj8Var, mj8 mj8Var2) {
    }
}
