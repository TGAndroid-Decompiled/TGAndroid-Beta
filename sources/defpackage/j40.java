package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements vo8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, wo8 wo8Var, wo8 wo8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(sz6 sz6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(sz6 sz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(h2c h2cVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(c94 c94Var) {
        byte b = this.a;
    }

    @Override
    public final void F(c94 c94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q40) obj).h(c94Var);
                return;
            case 1:
                fy9 fy9Var = (fy9) obj;
                qw9 qw9Var = fy9Var.m;
                qw9Var.b("preview player error: code=" + c94Var.a);
                fy9Var.h(c94Var);
                return;
            case 2:
                bg4.e("[RtmpStream] player error", c94Var);
                o0a o0aVar = (o0a) obj;
                o0aVar.j.clear();
                q94 q94Var = o0aVar.f;
                if (q94Var != null) {
                    q94Var.t();
                    o0aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(ii9 ii9Var) {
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
                tpc tpcVar = (tpc) this.b;
                if (!tpcVar.I && i == 3) {
                    tpcVar.I = true;
                    if (tpcVar.H && tpcVar.J) {
                        tpcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(io8 io8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(to8 to8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(km7 km7Var) {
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
                q40 q40Var = (q40) obj;
                h40 h40Var = q40Var.E;
                Handler handler = q40Var.i;
                if (q40Var.u != z) {
                    q40Var.u = z;
                    handler.removeCallbacks(h40Var);
                    if (z) {
                        handler.post(h40Var);
                    }
                    q40Var.f.getClass();
                    q40Var.n();
                    return;
                }
                return;
            case 1:
                fy9 fy9Var = (fy9) obj;
                if (fy9Var.b0 == 5) {
                    fy9Var.z(z);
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
    public final void b(qqc qqcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                n0a n0aVar = ((o0a) this.b).g;
                if (n0aVar != null && (i = qqcVar.a) > 0 && (i2 = qqcVar.b) > 0) {
                    n0aVar.a(i, i2);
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
    public final void d(uo8 uo8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                za0 za0Var = (za0) this.b;
                ((wnb) za0Var.g).a();
                ((xnb) za0Var.h).a();
                ((ynb) za0Var.i).a();
                ((znb) za0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e(int i) {
        byte b = this.a;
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
    public final void h(int i) {
        byte b = this.a;
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(y00 y00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(icc iccVar) {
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
                fy9 fy9Var = (fy9) this.b;
                if (fy9Var.b0 == 5) {
                    ((r) fy9Var.d.b).o();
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
    public final void r(int i, kz6 kz6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        q94 q94Var;
        q94 q94Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                q40 q40Var = (q40) obj;
                if (i == 4 && q40Var.G == 5 && (q94Var = q40Var.A) != null) {
                    q94Var.k1(q40Var.r);
                    q40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                fy9 fy9Var = (fy9) obj;
                fy9Var.m.b("preview playback state=" + i);
                if (fy9Var.b0 == 5 && i == 4 && (q94Var2 = fy9Var.X) != null) {
                    q94Var2.k1(fy9Var.L);
                    fy9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                o0a o0aVar = (o0a) obj;
                if (i == 4) {
                    z = true;
                }
                o0aVar.l = z;
                if (o0aVar.f != null) {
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
                    sb.append(o0aVar.f.l0());
                    sb.append("/");
                    sb.append(o0aVar.j.size());
                    sb.append(" +");
                    sb.append(o0aVar.f.n());
                    sb.append(" ms");
                    o0aVar.a(sb.toString());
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
    public final void x(i73 i73Var) {
        byte b = this.a;
    }

    @Override
    public final void z(lcc lccVar) {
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

    private final void A0(sz6 sz6Var) {
    }

    private final void B0(sz6 sz6Var) {
    }

    private final void C0(sz6 sz6Var) {
    }

    private final void D0(sz6 sz6Var) {
    }

    private final void E0(sz6 sz6Var) {
    }

    private final void F0(km7 km7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(km7 km7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(km7 km7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(km7 km7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(km7 km7Var) {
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

    private final void O(to8 to8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(io8 io8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(to8 to8Var) {
    }

    private final void Q0(io8 io8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(to8 to8Var) {
    }

    private final void R0(io8 io8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(to8 to8Var) {
    }

    private final void S0(io8 io8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(to8 to8Var) {
    }

    private final void T0(io8 io8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(i73 i73Var) {
    }

    private final void U0(int i) {
    }

    private final void V(ii9 ii9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(i73 i73Var) {
    }

    private final void W0(int i) {
    }

    private final void X(ii9 ii9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(i73 i73Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(ii9 ii9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(y00 y00Var) {
    }

    private final void a0(i73 i73Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(ii9 ii9Var) {
    }

    private final void b1(c94 c94Var) {
    }

    private final void c0(i73 i73Var) {
    }

    private final void c1(c94 c94Var) {
    }

    private final void d0(ii9 ii9Var) {
    }

    private final void d1(c94 c94Var) {
    }

    private final void e0(uo8 uo8Var) {
    }

    private final void e1(c94 c94Var) {
    }

    private final void e2(icc iccVar) {
    }

    private final void f0(uo8 uo8Var) {
    }

    private final void f1(c94 c94Var) {
    }

    private final void f2(icc iccVar) {
    }

    private final void g0(uo8 uo8Var) {
    }

    private final void g1(c94 c94Var) {
    }

    private final void g2(icc iccVar) {
    }

    private final void h0(uo8 uo8Var) {
    }

    private final void h1(c94 c94Var) {
    }

    private final void h2(icc iccVar) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(icc iccVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(lcc lccVar) {
    }

    private final void k(y00 y00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(lcc lccVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(lcc lccVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(sz6 sz6Var) {
    }

    private final void m2(lcc lccVar) {
    }

    private final void n(y00 y00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(sz6 sz6Var) {
    }

    private final void n2(lcc lccVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(sz6 sz6Var) {
    }

    private final void o2(qqc qqcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(sz6 sz6Var) {
    }

    private final void p2(qqc qqcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(sz6 sz6Var) {
    }

    private final void q2(qqc qqcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(qqc qqcVar) {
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

    private final void Z1(h2c h2cVar, int i) {
    }

    private final void a2(h2c h2cVar, int i) {
    }

    private final void b2(h2c h2cVar, int i) {
    }

    private final void c2(h2c h2cVar, int i) {
    }

    private final void d2(h2c h2cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, kz6 kz6Var) {
    }

    private final void w0(int i, kz6 kz6Var) {
    }

    private final void x0(int i, kz6 kz6Var) {
    }

    private final void y0(int i, kz6 kz6Var) {
    }

    private final void z0(int i, kz6 kz6Var) {
    }

    private final void A1(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    private final void s1(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    private final void u1(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    private final void w1(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    private final void y1(int i, wo8 wo8Var, wo8 wo8Var2) {
    }
}
