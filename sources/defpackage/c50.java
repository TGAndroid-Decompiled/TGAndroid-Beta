package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class c50 implements no8 {
    public final byte a;
    public final Object b;

    public c50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ixe ixeVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, oo8 oo8Var, oo8 oo8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(vz6 vz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(vz6 vz6Var) {
        byte b = this.a;
    }

    @Override
    public final void E(cne cneVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(n94 n94Var) {
        byte b = this.a;
    }

    @Override
    public final void G(n94 n94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j50) obj).h(n94Var);
                return;
            case 1:
                ox9 ox9Var = (ox9) obj;
                rv9 rv9Var = ox9Var.o;
                rv9Var.b("preview player error: code=" + n94Var.a);
                if (ox9Var.l0 != 5) {
                    ox9Var.l(n94Var);
                    return;
                }
                ox9Var.B();
                ox9Var.d.getClass();
                ox9Var.v();
                return;
            case 2:
                tg4.e("[RtmpStream] player error", n94Var);
                wz9 wz9Var = (wz9) obj;
                wz9Var.j.clear();
                ea4 ea4Var = wz9Var.f;
                if (ea4Var != null) {
                    ea4Var.t();
                    wz9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(oh9 oh9Var) {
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
                ccf ccfVar = (ccf) this.b;
                if (!ccfVar.L && i == 3) {
                    ccfVar.L = true;
                    if (ccfVar.K && ccfVar.M) {
                        ccfVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(zn8 zn8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(lo8 lo8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(jm7 jm7Var) {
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
                j50 j50Var = (j50) obj;
                a50 a50Var = j50Var.E;
                Handler handler = j50Var.i;
                if (j50Var.u != z) {
                    j50Var.u = z;
                    handler.removeCallbacks(a50Var);
                    if (z) {
                        handler.post(a50Var);
                    }
                    j50Var.f.getClass();
                    j50Var.n();
                    return;
                }
                return;
            case 1:
                ox9 ox9Var = (ox9) obj;
                if (ox9Var.l0 == 5) {
                    ox9Var.J(z);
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
    public final void c(int i) {
        byte b = this.a;
    }

    @Override
    public final void e(edf edfVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                vz9 vz9Var = ((wz9) this.b).g;
                if (vz9Var != null && (i = edfVar.a) > 0 && (i2 = edfVar.b) > 0) {
                    vz9Var.a(i, i2);
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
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
    public final void i(mo8 mo8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                sb0 sb0Var = (sb0) this.b;
                ((zlb) sb0Var.g).a();
                ((amb) sb0Var.h).a();
                ((bmb) sb0Var.i).a();
                ((cmb) sb0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(n10 n10Var) {
        byte b = this.a;
    }

    @Override
    public final void m(fxe fxeVar) {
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
                ox9 ox9Var = (ox9) this.b;
                if (ox9Var.l0 == 5) {
                    s sVar = (s) ox9Var.d.a;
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
        ea4 ea4Var;
        ea4 ea4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                j50 j50Var = (j50) obj;
                if (i == 4 && j50Var.G == 5 && (ea4Var = j50Var.A) != null) {
                    ea4Var.l1(j50Var.r);
                    j50Var.A.V(false);
                    return;
                }
                return;
            case 1:
                ox9 ox9Var = (ox9) obj;
                ox9Var.o.b("preview playback state=" + i);
                if (ox9Var.l0 == 5 && i == 4 && (ea4Var2 = ox9Var.e0) != null) {
                    ea4Var2.l1(ox9Var.S);
                    ox9Var.e0.V(true);
                    return;
                }
                return;
            case 2:
                wz9 wz9Var = (wz9) obj;
                if (i == 4) {
                    z = true;
                }
                wz9Var.l = z;
                if (wz9Var.f != null) {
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
                    sb.append(wz9Var.f.l0());
                    sb.append("/");
                    sb.append(wz9Var.j.size());
                    sb.append(" +");
                    sb.append(wz9Var.f.k());
                    sb.append(" ms");
                    wz9Var.a(sb.toString());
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
    public final void y(k63 k63Var) {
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

    private final void F0(jm7 jm7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(jm7 jm7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(jm7 jm7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(jm7 jm7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(jm7 jm7Var) {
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

    private final void O(lo8 lo8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(zn8 zn8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(lo8 lo8Var) {
    }

    private final void Q0(zn8 zn8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(lo8 lo8Var) {
    }

    private final void R0(zn8 zn8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(lo8 lo8Var) {
    }

    private final void S0(zn8 zn8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(lo8 lo8Var) {
    }

    private final void T0(zn8 zn8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(k63 k63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(oh9 oh9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(k63 k63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(oh9 oh9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(k63 k63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(oh9 oh9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(n10 n10Var) {
    }

    private final void a0(k63 k63Var) {
    }

    private final void a1(int i) {
    }

    private final void b(n10 n10Var) {
    }

    private final void b0(oh9 oh9Var) {
    }

    private final void b1(n94 n94Var) {
    }

    private final void c0(k63 k63Var) {
    }

    private final void c1(n94 n94Var) {
    }

    private final void d(n10 n10Var) {
    }

    private final void d0(oh9 oh9Var) {
    }

    private final void d1(n94 n94Var) {
    }

    private final void e0(mo8 mo8Var) {
    }

    private final void e1(n94 n94Var) {
    }

    private final void e2(fxe fxeVar) {
    }

    private final void f0(mo8 mo8Var) {
    }

    private final void f1(n94 n94Var) {
    }

    private final void f2(fxe fxeVar) {
    }

    private final void g0(mo8 mo8Var) {
    }

    private final void g1(n94 n94Var) {
    }

    private final void g2(fxe fxeVar) {
    }

    private final void h0(mo8 mo8Var) {
    }

    private final void h1(n94 n94Var) {
    }

    private final void h2(fxe fxeVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(fxe fxeVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(ixe ixeVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(ixe ixeVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(ixe ixeVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(vz6 vz6Var) {
    }

    private final void m2(ixe ixeVar) {
    }

    private final void n(n10 n10Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(vz6 vz6Var) {
    }

    private final void n2(ixe ixeVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(vz6 vz6Var) {
    }

    private final void o2(edf edfVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(vz6 vz6Var) {
    }

    private final void p2(edf edfVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(vz6 vz6Var) {
    }

    private final void q2(edf edfVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(edf edfVar) {
    }

    private final void s(n10 n10Var) {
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

    private final void Z1(cne cneVar, int i) {
    }

    private final void a2(cne cneVar, int i) {
    }

    private final void b2(cne cneVar, int i) {
    }

    private final void c2(cne cneVar, int i) {
    }

    private final void d2(cne cneVar, int i) {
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

    private final void A1(int i, oo8 oo8Var, oo8 oo8Var2) {
    }

    private final void s1(int i, oo8 oo8Var, oo8 oo8Var2) {
    }

    private final void u1(int i, oo8 oo8Var, oo8 oo8Var2) {
    }

    private final void w1(int i, oo8 oo8Var, oo8 oo8Var2) {
    }

    private final void y1(int i, oo8 oo8Var, oo8 oo8Var2) {
    }
}
