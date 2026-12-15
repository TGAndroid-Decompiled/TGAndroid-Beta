package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements wo8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, xo8 xo8Var, xo8 xo8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(tz6 tz6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(tz6 tz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(j2c j2cVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(d94 d94Var) {
        byte b = this.a;
    }

    @Override
    public final void F(d94 d94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q40) obj).h(d94Var);
                return;
            case 1:
                gy9 gy9Var = (gy9) obj;
                rw9 rw9Var = gy9Var.m;
                rw9Var.b("preview player error: code=" + d94Var.a);
                gy9Var.h(d94Var);
                return;
            case 2:
                cg4.e("[RtmpStream] player error", d94Var);
                p0a p0aVar = (p0a) obj;
                p0aVar.j.clear();
                r94 r94Var = p0aVar.f;
                if (r94Var != null) {
                    r94Var.t();
                    p0aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(ji9 ji9Var) {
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
                vpc vpcVar = (vpc) this.b;
                if (!vpcVar.I && i == 3) {
                    vpcVar.I = true;
                    if (vpcVar.H && vpcVar.J) {
                        vpcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(jo8 jo8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(uo8 uo8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(lm7 lm7Var) {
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
                gy9 gy9Var = (gy9) obj;
                if (gy9Var.b0 == 5) {
                    gy9Var.z(z);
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
    public final void b(sqc sqcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                o0a o0aVar = ((p0a) this.b).g;
                if (o0aVar != null && (i = sqcVar.a) > 0 && (i2 = sqcVar.b) > 0) {
                    o0aVar.a(i, i2);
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
    public final void d(vo8 vo8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                za0 za0Var = (za0) this.b;
                ((znb) za0Var.g).a();
                ((aob) za0Var.h).a();
                ((bob) za0Var.i).a();
                ((cob) za0Var.j).a();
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
    public final void m(kcc kccVar) {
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
                gy9 gy9Var = (gy9) this.b;
                if (gy9Var.b0 == 5) {
                    ((r) gy9Var.d.b).o();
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
    public final void r(int i, lz6 lz6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        r94 r94Var;
        r94 r94Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                q40 q40Var = (q40) obj;
                if (i == 4 && q40Var.G == 5 && (r94Var = q40Var.A) != null) {
                    r94Var.k1(q40Var.r);
                    q40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                gy9 gy9Var = (gy9) obj;
                gy9Var.m.b("preview playback state=" + i);
                if (gy9Var.b0 == 5 && i == 4 && (r94Var2 = gy9Var.X) != null) {
                    r94Var2.k1(gy9Var.L);
                    gy9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                p0a p0aVar = (p0a) obj;
                if (i == 4) {
                    z = true;
                }
                p0aVar.l = z;
                if (p0aVar.f != null) {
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
                    sb.append(p0aVar.f.l0());
                    sb.append("/");
                    sb.append(p0aVar.j.size());
                    sb.append(" +");
                    sb.append(p0aVar.f.n());
                    sb.append(" ms");
                    p0aVar.a(sb.toString());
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
    public final void z(ncc nccVar) {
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

    private final void A0(tz6 tz6Var) {
    }

    private final void B0(tz6 tz6Var) {
    }

    private final void C0(tz6 tz6Var) {
    }

    private final void D0(tz6 tz6Var) {
    }

    private final void E0(tz6 tz6Var) {
    }

    private final void F0(lm7 lm7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(lm7 lm7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(lm7 lm7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(lm7 lm7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(lm7 lm7Var) {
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

    private final void O(uo8 uo8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(jo8 jo8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(uo8 uo8Var) {
    }

    private final void Q0(jo8 jo8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(uo8 uo8Var) {
    }

    private final void R0(jo8 jo8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(uo8 uo8Var) {
    }

    private final void S0(jo8 jo8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(uo8 uo8Var) {
    }

    private final void T0(jo8 jo8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(i73 i73Var) {
    }

    private final void U0(int i) {
    }

    private final void V(ji9 ji9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(i73 i73Var) {
    }

    private final void W0(int i) {
    }

    private final void X(ji9 ji9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(i73 i73Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(ji9 ji9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(y00 y00Var) {
    }

    private final void a0(i73 i73Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(ji9 ji9Var) {
    }

    private final void b1(d94 d94Var) {
    }

    private final void c0(i73 i73Var) {
    }

    private final void c1(d94 d94Var) {
    }

    private final void d0(ji9 ji9Var) {
    }

    private final void d1(d94 d94Var) {
    }

    private final void e0(vo8 vo8Var) {
    }

    private final void e1(d94 d94Var) {
    }

    private final void e2(kcc kccVar) {
    }

    private final void f0(vo8 vo8Var) {
    }

    private final void f1(d94 d94Var) {
    }

    private final void f2(kcc kccVar) {
    }

    private final void g0(vo8 vo8Var) {
    }

    private final void g1(d94 d94Var) {
    }

    private final void g2(kcc kccVar) {
    }

    private final void h0(vo8 vo8Var) {
    }

    private final void h1(d94 d94Var) {
    }

    private final void h2(kcc kccVar) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(kcc kccVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(ncc nccVar) {
    }

    private final void k(y00 y00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(ncc nccVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(ncc nccVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(tz6 tz6Var) {
    }

    private final void m2(ncc nccVar) {
    }

    private final void n(y00 y00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(tz6 tz6Var) {
    }

    private final void n2(ncc nccVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(tz6 tz6Var) {
    }

    private final void o2(sqc sqcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(tz6 tz6Var) {
    }

    private final void p2(sqc sqcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(tz6 tz6Var) {
    }

    private final void q2(sqc sqcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(sqc sqcVar) {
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

    private final void Z1(j2c j2cVar, int i) {
    }

    private final void a2(j2c j2cVar, int i) {
    }

    private final void b2(j2c j2cVar, int i) {
    }

    private final void c2(j2c j2cVar, int i) {
    }

    private final void d2(j2c j2cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, lz6 lz6Var) {
    }

    private final void w0(int i, lz6 lz6Var) {
    }

    private final void x0(int i, lz6 lz6Var) {
    }

    private final void y0(int i, lz6 lz6Var) {
    }

    private final void z0(int i, lz6 lz6Var) {
    }

    private final void A1(int i, xo8 xo8Var, xo8 xo8Var2) {
    }

    private final void s1(int i, xo8 xo8Var, xo8 xo8Var2) {
    }

    private final void u1(int i, xo8 xo8Var, xo8 xo8Var2) {
    }

    private final void w1(int i, xo8 xo8Var, xo8 xo8Var2) {
    }

    private final void y1(int i, xo8 xo8Var, xo8 xo8Var2) {
    }
}
