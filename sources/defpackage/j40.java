package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements yo8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, zo8 zo8Var, zo8 zo8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(vz6 vz6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(vz6 vz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(l2c l2cVar, int i) {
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
                iy9 iy9Var = (iy9) obj;
                tw9 tw9Var = iy9Var.m;
                tw9Var.b("preview player error: code=" + d94Var.a);
                iy9Var.h(d94Var);
                return;
            case 2:
                cg4.e("[RtmpStream] player error", d94Var);
                r0a r0aVar = (r0a) obj;
                r0aVar.j.clear();
                r94 r94Var = r0aVar.f;
                if (r94Var != null) {
                    r94Var.t();
                    r0aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(li9 li9Var) {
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
                xpc xpcVar = (xpc) this.b;
                if (!xpcVar.I && i == 3) {
                    xpcVar.I = true;
                    if (xpcVar.H && xpcVar.J) {
                        xpcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(lo8 lo8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(wo8 wo8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(nm7 nm7Var) {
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
                iy9 iy9Var = (iy9) obj;
                if (iy9Var.b0 == 5) {
                    iy9Var.z(z);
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
    public final void b(uqc uqcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                q0a q0aVar = ((r0a) this.b).g;
                if (q0aVar != null && (i = uqcVar.a) > 0 && (i2 = uqcVar.b) > 0) {
                    q0aVar.a(i, i2);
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
    public final void d(xo8 xo8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                za0 za0Var = (za0) this.b;
                ((bob) za0Var.g).a();
                ((cob) za0Var.h).a();
                ((dob) za0Var.i).a();
                ((eob) za0Var.j).a();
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
    public final void m(mcc mccVar) {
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
                iy9 iy9Var = (iy9) this.b;
                if (iy9Var.b0 == 5) {
                    ((r) iy9Var.d.b).o();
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
    public final void r(int i, nz6 nz6Var) {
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
                iy9 iy9Var = (iy9) obj;
                iy9Var.m.b("preview playback state=" + i);
                if (iy9Var.b0 == 5 && i == 4 && (r94Var2 = iy9Var.X) != null) {
                    r94Var2.k1(iy9Var.L);
                    iy9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                r0a r0aVar = (r0a) obj;
                if (i == 4) {
                    z = true;
                }
                r0aVar.l = z;
                if (r0aVar.f != null) {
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
                    sb.append(r0aVar.f.l0());
                    sb.append("/");
                    sb.append(r0aVar.j.size());
                    sb.append(" +");
                    sb.append(r0aVar.f.n());
                    sb.append(" ms");
                    r0aVar.a(sb.toString());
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
    public final void z(pcc pccVar) {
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

    private final void A0(vz6 vz6Var) {
    }

    private final void B0(vz6 vz6Var) {
    }

    private final void C0(vz6 vz6Var) {
    }

    private final void D0(vz6 vz6Var) {
    }

    private final void E0(vz6 vz6Var) {
    }

    private final void F0(nm7 nm7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(nm7 nm7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(nm7 nm7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(nm7 nm7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(nm7 nm7Var) {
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

    private final void O(wo8 wo8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(lo8 lo8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(wo8 wo8Var) {
    }

    private final void Q0(lo8 lo8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(wo8 wo8Var) {
    }

    private final void R0(lo8 lo8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(wo8 wo8Var) {
    }

    private final void S0(lo8 lo8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(wo8 wo8Var) {
    }

    private final void T0(lo8 lo8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(i73 i73Var) {
    }

    private final void U0(int i) {
    }

    private final void V(li9 li9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(i73 i73Var) {
    }

    private final void W0(int i) {
    }

    private final void X(li9 li9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(i73 i73Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(li9 li9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(y00 y00Var) {
    }

    private final void a0(i73 i73Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(li9 li9Var) {
    }

    private final void b1(d94 d94Var) {
    }

    private final void c0(i73 i73Var) {
    }

    private final void c1(d94 d94Var) {
    }

    private final void d0(li9 li9Var) {
    }

    private final void d1(d94 d94Var) {
    }

    private final void e0(xo8 xo8Var) {
    }

    private final void e1(d94 d94Var) {
    }

    private final void e2(mcc mccVar) {
    }

    private final void f0(xo8 xo8Var) {
    }

    private final void f1(d94 d94Var) {
    }

    private final void f2(mcc mccVar) {
    }

    private final void g0(xo8 xo8Var) {
    }

    private final void g1(d94 d94Var) {
    }

    private final void g2(mcc mccVar) {
    }

    private final void h0(xo8 xo8Var) {
    }

    private final void h1(d94 d94Var) {
    }

    private final void h2(mcc mccVar) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(mcc mccVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(pcc pccVar) {
    }

    private final void k(y00 y00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(pcc pccVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(pcc pccVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(vz6 vz6Var) {
    }

    private final void m2(pcc pccVar) {
    }

    private final void n(y00 y00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(vz6 vz6Var) {
    }

    private final void n2(pcc pccVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(vz6 vz6Var) {
    }

    private final void o2(uqc uqcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(vz6 vz6Var) {
    }

    private final void p2(uqc uqcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(vz6 vz6Var) {
    }

    private final void q2(uqc uqcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(uqc uqcVar) {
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

    private final void Z1(l2c l2cVar, int i) {
    }

    private final void a2(l2c l2cVar, int i) {
    }

    private final void b2(l2c l2cVar, int i) {
    }

    private final void c2(l2c l2cVar, int i) {
    }

    private final void d2(l2c l2cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, nz6 nz6Var) {
    }

    private final void w0(int i, nz6 nz6Var) {
    }

    private final void x0(int i, nz6 nz6Var) {
    }

    private final void y0(int i, nz6 nz6Var) {
    }

    private final void z0(int i, nz6 nz6Var) {
    }

    private final void A1(int i, zo8 zo8Var, zo8 zo8Var2) {
    }

    private final void s1(int i, zo8 zo8Var, zo8 zo8Var2) {
    }

    private final void u1(int i, zo8 zo8Var, zo8 zo8Var2) {
    }

    private final void w1(int i, zo8 zo8Var, zo8 zo8Var2) {
    }

    private final void y1(int i, zo8 zo8Var, zo8 zo8Var2) {
    }
}
