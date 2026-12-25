package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class t50 implements cw8 {
    public final byte a;
    public final Object b;

    public t50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(tlc tlcVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, dw8 dw8Var, dw8 dw8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(l67 l67Var) {
        byte b = this.a;
    }

    @Override
    public final void D(l67 l67Var) {
        byte b = this.a;
    }

    @Override
    public final void E(lbc lbcVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(hd4 hd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(hd4 hd4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a60) obj).h(hd4Var);
                return;
            case 1:
                f6a f6aVar = (f6a) obj;
                f4a f4aVar = f6aVar.o;
                f4aVar.b("preview player error: code=" + hd4Var.a);
                if (f6aVar.l0 != 5) {
                    f6aVar.l(hd4Var);
                    return;
                }
                f6aVar.B();
                f6aVar.d.getClass();
                f6aVar.v();
                return;
            case 2:
                rk4.e("[RtmpStream] player error", hd4Var);
                s8a s8aVar = (s8a) obj;
                s8aVar.j.clear();
                yd4 yd4Var = s8aVar.f;
                if (yd4Var != null) {
                    yd4Var.t();
                    s8aVar.f.d();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(zp9 zp9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            default:
                a1d a1dVar = (a1d) this.b;
                if (!a1dVar.L && i == 3) {
                    a1dVar.L = true;
                    if (a1dVar.K && a1dVar.M) {
                        a1dVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(ov8 ov8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(aw8 aw8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(ct7 ct7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a60 a60Var = (a60) obj;
                r50 r50Var = a60Var.E;
                Handler handler = a60Var.i;
                if (a60Var.u != z) {
                    a60Var.u = z;
                    handler.removeCallbacks(r50Var);
                    if (z) {
                        handler.post(r50Var);
                    }
                    a60Var.f.getClass();
                    a60Var.n();
                    return;
                }
                return;
            case 1:
                f6a f6aVar = (f6a) obj;
                if (f6aVar.l0 == 5) {
                    f6aVar.J(z);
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
    public final void b(a2d a2dVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                r8a r8aVar = ((s8a) this.b).g;
                if (r8aVar != null && (i = a2dVar.a) > 0 && (i2 = a2dVar.b) > 0) {
                    r8aVar.a(i, i2);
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
    public final void d(bw8 bw8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                kc0 kc0Var = (kc0) this.b;
                ((wwb) kc0Var.g).a();
                ((xwb) kc0Var.h).a();
                ((ywb) kc0Var.i).a();
                ((zwb) kc0Var.j).a();
                return;
            default:
                return;
        }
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
    public final void h(int i) {
        byte b = this.a;
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(e20 e20Var) {
        byte b = this.a;
    }

    @Override
    public final void n(qlc qlcVar) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                f6a f6aVar = (f6a) this.b;
                if (f6aVar.l0 == 5) {
                    s sVar = (s) f6aVar.d.b;
                    sVar.D(true);
                    sVar.w();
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
    public final void p(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void q(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void r(float f) {
        byte b = this.a;
    }

    @Override
    public final void s(int i, d67 d67Var) {
        byte b = this.a;
    }

    @Override
    public final void u(int i) {
        yd4 yd4Var;
        yd4 yd4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                a60 a60Var = (a60) obj;
                if (i == 4 && a60Var.G == 5 && (yd4Var = a60Var.A) != null) {
                    yd4Var.l1(a60Var.r);
                    a60Var.A.V(false);
                    return;
                }
                return;
            case 1:
                f6a f6aVar = (f6a) obj;
                f6aVar.o.b("preview playback state=" + i);
                if (f6aVar.l0 == 5 && i == 4 && (yd4Var2 = f6aVar.e0) != null) {
                    yd4Var2.l1(f6aVar.S);
                    f6aVar.e0.V(true);
                    return;
                }
                return;
            case 2:
                s8a s8aVar = (s8a) obj;
                if (i == 4) {
                    z = true;
                }
                s8aVar.l = z;
                if (s8aVar.f != null) {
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
                    sb.append(s8aVar.f.l0());
                    sb.append("/");
                    sb.append(s8aVar.j.size());
                    sb.append(" +");
                    sb.append(s8aVar.f.k());
                    sb.append(" ms");
                    s8aVar.a(sb.toString());
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void w(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void y(n93 n93Var) {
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

    private final void A0(l67 l67Var) {
    }

    private final void B0(l67 l67Var) {
    }

    private final void C0(l67 l67Var) {
    }

    private final void D0(l67 l67Var) {
    }

    private final void E0(l67 l67Var) {
    }

    private final void F0(ct7 ct7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(ct7 ct7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(ct7 ct7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(ct7 ct7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(ct7 ct7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N1(boolean z) {
    }

    private final void O(aw8 aw8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(ov8 ov8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(aw8 aw8Var) {
    }

    private final void Q0(ov8 ov8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(aw8 aw8Var) {
    }

    private final void R0(ov8 ov8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(aw8 aw8Var) {
    }

    private final void S0(ov8 ov8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(aw8 aw8Var) {
    }

    private final void T0(ov8 ov8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(n93 n93Var) {
    }

    private final void U0(int i) {
    }

    private final void V(zp9 zp9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(n93 n93Var) {
    }

    private final void W0(int i) {
    }

    private final void X(zp9 zp9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(n93 n93Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(zp9 zp9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(e20 e20Var) {
    }

    private final void a0(n93 n93Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(zp9 zp9Var) {
    }

    private final void b1(hd4 hd4Var) {
    }

    private final void c0(n93 n93Var) {
    }

    private final void c1(hd4 hd4Var) {
    }

    private final void d0(zp9 zp9Var) {
    }

    private final void d1(hd4 hd4Var) {
    }

    private final void e0(bw8 bw8Var) {
    }

    private final void e1(hd4 hd4Var) {
    }

    private final void e2(qlc qlcVar) {
    }

    private final void f0(bw8 bw8Var) {
    }

    private final void f1(hd4 hd4Var) {
    }

    private final void f2(qlc qlcVar) {
    }

    private final void g0(bw8 bw8Var) {
    }

    private final void g1(hd4 hd4Var) {
    }

    private final void g2(qlc qlcVar) {
    }

    private final void h0(bw8 bw8Var) {
    }

    private final void h1(hd4 hd4Var) {
    }

    private final void h2(qlc qlcVar) {
    }

    private final void i(e20 e20Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(qlc qlcVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(tlc tlcVar) {
    }

    private final void k(e20 e20Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(tlc tlcVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(tlc tlcVar) {
    }

    private final void m(e20 e20Var) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(l67 l67Var) {
    }

    private final void m2(tlc tlcVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(l67 l67Var) {
    }

    private final void n2(tlc tlcVar) {
    }

    private final void o(e20 e20Var) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(l67 l67Var) {
    }

    private final void o2(a2d a2dVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(l67 l67Var) {
    }

    private final void p2(a2d a2dVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(l67 l67Var) {
    }

    private final void q2(a2d a2dVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(a2d a2dVar) {
    }

    private final void s0(boolean z) {
    }

    private final void s2(float f) {
    }

    private final void t(int i) {
    }

    private final void t0(boolean z) {
    }

    private final void t1(int i) {
    }

    private final void t2(float f) {
    }

    private final void u0(boolean z) {
    }

    private final void u2(float f) {
    }

    private final void v(int i) {
    }

    private final void v1(int i) {
    }

    private final void v2(float f) {
    }

    private final void w2(float f) {
    }

    private final void x(int i) {
    }

    private final void x1(int i) {
    }

    private final void z(int i) {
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

    private final void Z1(lbc lbcVar, int i) {
    }

    private final void a2(lbc lbcVar, int i) {
    }

    private final void b2(lbc lbcVar, int i) {
    }

    private final void c2(lbc lbcVar, int i) {
    }

    private final void d2(lbc lbcVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, d67 d67Var) {
    }

    private final void w0(int i, d67 d67Var) {
    }

    private final void x0(int i, d67 d67Var) {
    }

    private final void y0(int i, d67 d67Var) {
    }

    private final void z0(int i, d67 d67Var) {
    }

    private final void A1(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    private final void s1(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    private final void u1(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    private final void w1(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    private final void y1(int i, dw8 dw8Var, dw8 dw8Var2) {
    }
}
