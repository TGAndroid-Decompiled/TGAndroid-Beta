package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements sn8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, tn8 tn8Var, tn8 tn8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(uy6 uy6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(uy6 uy6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(j0c j0cVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(m84 m84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(m84 m84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p40) obj).h(m84Var);
                return;
            case 1:
                ww9 ww9Var = (ww9) obj;
                gv9 gv9Var = ww9Var.m;
                gv9Var.b("preview player error: code=" + m84Var.a);
                ww9Var.h(m84Var);
                return;
            case 2:
                lf4.e("[RtmpStream] player error", m84Var);
                gz9 gz9Var = (gz9) obj;
                gz9Var.j.clear();
                a94 a94Var = gz9Var.f;
                if (a94Var != null) {
                    a94Var.t();
                    gz9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(dh9 dh9Var) {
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
                tnc tncVar = (tnc) this.b;
                if (!tncVar.I && i == 3) {
                    tncVar.I = true;
                    if (tncVar.H && tncVar.J) {
                        tncVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(fn8 fn8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(qn8 qn8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(kl7 kl7Var) {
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
                    p40Var.n();
                    return;
                }
                return;
            case 1:
                ww9 ww9Var = (ww9) obj;
                if (ww9Var.b0 == 5) {
                    ww9Var.z(z);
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
    public final void b(poc pocVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                fz9 fz9Var = ((gz9) this.b).g;
                if (fz9Var != null && (i = pocVar.a) > 0 && (i2 = pocVar.b) > 0) {
                    fz9Var.a(i, i2);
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
    public final void e(rn8 rn8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                ya0 ya0Var = (ya0) this.b;
                ((dmb) ya0Var.g).a();
                ((emb) ya0Var.h).a();
                ((fmb) ya0Var.i).a();
                ((gmb) ya0Var.j).a();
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
    public final void l(x00 x00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(iac iacVar) {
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
                ww9 ww9Var = (ww9) this.b;
                if (ww9Var.b0 == 5) {
                    ((r) ww9Var.d.b).o();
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
    public final void r(int i, my6 my6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        a94 a94Var;
        a94 a94Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                p40 p40Var = (p40) obj;
                if (i == 4 && p40Var.G == 5 && (a94Var = p40Var.A) != null) {
                    a94Var.k1(p40Var.r);
                    p40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                ww9 ww9Var = (ww9) obj;
                ww9Var.m.b("preview playback state=" + i);
                if (ww9Var.b0 == 5 && i == 4 && (a94Var2 = ww9Var.X) != null) {
                    a94Var2.k1(ww9Var.L);
                    ww9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                gz9 gz9Var = (gz9) obj;
                if (i == 4) {
                    z = true;
                }
                gz9Var.l = z;
                if (gz9Var.f != null) {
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
                    sb.append(gz9Var.f.l0());
                    sb.append("/");
                    sb.append(gz9Var.j.size());
                    sb.append(" +");
                    sb.append(gz9Var.f.k());
                    sb.append(" ms");
                    gz9Var.a(sb.toString());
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
    public final void x(u63 u63Var) {
        byte b = this.a;
    }

    @Override
    public final void z(lac lacVar) {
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

    private final void A0(uy6 uy6Var) {
    }

    private final void B0(uy6 uy6Var) {
    }

    private final void C0(uy6 uy6Var) {
    }

    private final void D0(uy6 uy6Var) {
    }

    private final void E0(uy6 uy6Var) {
    }

    private final void F0(kl7 kl7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(kl7 kl7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(kl7 kl7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(kl7 kl7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(kl7 kl7Var) {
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

    private final void O(qn8 qn8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(fn8 fn8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(qn8 qn8Var) {
    }

    private final void Q0(fn8 fn8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(qn8 qn8Var) {
    }

    private final void R0(fn8 fn8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(qn8 qn8Var) {
    }

    private final void S0(fn8 fn8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(qn8 qn8Var) {
    }

    private final void T0(fn8 fn8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(u63 u63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(dh9 dh9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(u63 u63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(dh9 dh9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(u63 u63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(dh9 dh9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(x00 x00Var) {
    }

    private final void a0(u63 u63Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(dh9 dh9Var) {
    }

    private final void b1(m84 m84Var) {
    }

    private final void c0(u63 u63Var) {
    }

    private final void c1(m84 m84Var) {
    }

    private final void d0(dh9 dh9Var) {
    }

    private final void d1(m84 m84Var) {
    }

    private final void e0(rn8 rn8Var) {
    }

    private final void e1(m84 m84Var) {
    }

    private final void e2(iac iacVar) {
    }

    private final void f0(rn8 rn8Var) {
    }

    private final void f1(m84 m84Var) {
    }

    private final void f2(iac iacVar) {
    }

    private final void g0(rn8 rn8Var) {
    }

    private final void g1(m84 m84Var) {
    }

    private final void g2(iac iacVar) {
    }

    private final void h0(rn8 rn8Var) {
    }

    private final void h1(m84 m84Var) {
    }

    private final void h2(iac iacVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(iac iacVar) {
    }

    private final void j(x00 x00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(lac lacVar) {
    }

    private final void k(x00 x00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(lac lacVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(lac lacVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(uy6 uy6Var) {
    }

    private final void m2(lac lacVar) {
    }

    private final void n(x00 x00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(uy6 uy6Var) {
    }

    private final void n2(lac lacVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(uy6 uy6Var) {
    }

    private final void o2(poc pocVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(uy6 uy6Var) {
    }

    private final void p2(poc pocVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(uy6 uy6Var) {
    }

    private final void q2(poc pocVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(poc pocVar) {
    }

    private final void s(x00 x00Var) {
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

    private final void Z1(j0c j0cVar, int i) {
    }

    private final void a2(j0c j0cVar, int i) {
    }

    private final void b2(j0c j0cVar, int i) {
    }

    private final void c2(j0c j0cVar, int i) {
    }

    private final void d2(j0c j0cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, my6 my6Var) {
    }

    private final void w0(int i, my6 my6Var) {
    }

    private final void x0(int i, my6 my6Var) {
    }

    private final void y0(int i, my6 my6Var) {
    }

    private final void z0(int i, my6 my6Var) {
    }

    private final void A1(int i, tn8 tn8Var, tn8 tn8Var2) {
    }

    private final void s1(int i, tn8 tn8Var, tn8 tn8Var2) {
    }

    private final void u1(int i, tn8 tn8Var, tn8 tn8Var2) {
    }

    private final void w1(int i, tn8 tn8Var, tn8 tn8Var2) {
    }

    private final void y1(int i, tn8 tn8Var, tn8 tn8Var2) {
    }
}
