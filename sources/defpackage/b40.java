package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class b40 implements mi8 {
    public final byte a;
    public final Object b;

    public b40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, ni8 ni8Var, ni8 ni8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(lv6 lv6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(lv6 lv6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(cvb cvbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(i74 i74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(i74 i74Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h40) obj).g(i74Var);
                return;
            case 1:
                bs9 bs9Var = (bs9) obj;
                mq9 mq9Var = bs9Var.m;
                mq9Var.b("preview player error: code=" + i74Var.a);
                bs9Var.h(i74Var);
                return;
            case 2:
                fd4.e("[RtmpStream] player error", i74Var);
                ku9 ku9Var = (ku9) obj;
                ku9Var.j.clear();
                v74 v74Var = ku9Var.f;
                if (v74Var != null) {
                    v74Var.t();
                    ku9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(bc9 bc9Var) {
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
                mic micVar = (mic) this.b;
                if (!micVar.I && i == 3) {
                    micVar.I = true;
                    if (micVar.H && micVar.J) {
                        micVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(zh8 zh8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(ki8 ki8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(yh7 yh7Var) {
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
                h40 h40Var = (h40) obj;
                z30 z30Var = h40Var.E;
                Handler handler = h40Var.i;
                if (h40Var.u != z) {
                    h40Var.u = z;
                    handler.removeCallbacks(z30Var);
                    if (z) {
                        handler.post(z30Var);
                    }
                    h40Var.f.getClass();
                    h40Var.m();
                    return;
                }
                return;
            case 1:
                bs9 bs9Var = (bs9) obj;
                if (bs9Var.b0 == 5) {
                    bs9Var.z(z);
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
    public final void a(ijc ijcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                ju9 ju9Var = ((ku9) this.b).g;
                if (ju9Var != null && (i = ijcVar.a) > 0 && (i2 = ijcVar.b) > 0) {
                    ju9Var.a(i, i2);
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
    public final void c(li8 li8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                qa0 qa0Var = (qa0) this.b;
                ((vgb) qa0Var.g).a();
                ((wgb) qa0Var.h).a();
                ((xgb) qa0Var.i).a();
                ((ygb) qa0Var.j).a();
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
    public final void l(o00 o00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(d5c d5cVar) {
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
                bs9 bs9Var = (bs9) this.b;
                if (bs9Var.b0 == 5) {
                    ((r) bs9Var.d.b).o();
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
    public final void r(int i, dv6 dv6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        v74 v74Var;
        v74 v74Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                h40 h40Var = (h40) obj;
                if (i == 4 && h40Var.G == 5 && (v74Var = h40Var.A) != null) {
                    v74Var.k1(h40Var.r);
                    h40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                bs9 bs9Var = (bs9) obj;
                bs9Var.m.b("preview playback state=" + i);
                if (bs9Var.b0 == 5 && i == 4 && (v74Var2 = bs9Var.X) != null) {
                    v74Var2.k1(bs9Var.L);
                    bs9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                ku9 ku9Var = (ku9) obj;
                if (i == 4) {
                    z = true;
                }
                ku9Var.l = z;
                if (ku9Var.f != null) {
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
                    sb.append(ku9Var.f.l0());
                    sb.append("/");
                    sb.append(ku9Var.j.size());
                    sb.append(" +");
                    sb.append(ku9Var.f.k());
                    sb.append(" ms");
                    ku9Var.c(sb.toString());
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
    public final void x(u53 u53Var) {
        byte b = this.a;
    }

    @Override
    public final void z(g5c g5cVar) {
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

    private final void A0(lv6 lv6Var) {
    }

    private final void B0(lv6 lv6Var) {
    }

    private final void C0(lv6 lv6Var) {
    }

    private final void D0(lv6 lv6Var) {
    }

    private final void E0(lv6 lv6Var) {
    }

    private final void F0(yh7 yh7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(yh7 yh7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(yh7 yh7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(yh7 yh7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(yh7 yh7Var) {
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

    private final void O(ki8 ki8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(zh8 zh8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(ki8 ki8Var) {
    }

    private final void Q0(zh8 zh8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(ki8 ki8Var) {
    }

    private final void R0(zh8 zh8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(ki8 ki8Var) {
    }

    private final void S0(zh8 zh8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(ki8 ki8Var) {
    }

    private final void T0(zh8 zh8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(u53 u53Var) {
    }

    private final void U0(int i) {
    }

    private final void V(bc9 bc9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(u53 u53Var) {
    }

    private final void W0(int i) {
    }

    private final void X(bc9 bc9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(u53 u53Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(bc9 bc9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(u53 u53Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(bc9 bc9Var) {
    }

    private final void b1(i74 i74Var) {
    }

    private final void c0(u53 u53Var) {
    }

    private final void c1(i74 i74Var) {
    }

    private final void d0(bc9 bc9Var) {
    }

    private final void d1(i74 i74Var) {
    }

    private final void e0(li8 li8Var) {
    }

    private final void e1(i74 i74Var) {
    }

    private final void e2(d5c d5cVar) {
    }

    private final void f0(li8 li8Var) {
    }

    private final void f1(i74 i74Var) {
    }

    private final void f2(d5c d5cVar) {
    }

    private final void g0(li8 li8Var) {
    }

    private final void g1(i74 i74Var) {
    }

    private final void g2(d5c d5cVar) {
    }

    private final void h0(li8 li8Var) {
    }

    private final void h1(i74 i74Var) {
    }

    private final void h2(d5c d5cVar) {
    }

    private final void i(o00 o00Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(d5c d5cVar) {
    }

    private final void j(o00 o00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(g5c g5cVar) {
    }

    private final void k(o00 o00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(g5c g5cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(g5c g5cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(lv6 lv6Var) {
    }

    private final void m2(g5c g5cVar) {
    }

    private final void n(o00 o00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(lv6 lv6Var) {
    }

    private final void n2(g5c g5cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(lv6 lv6Var) {
    }

    private final void o2(ijc ijcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(lv6 lv6Var) {
    }

    private final void p2(ijc ijcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(lv6 lv6Var) {
    }

    private final void q2(ijc ijcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(ijc ijcVar) {
    }

    private final void s(o00 o00Var) {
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

    private final void Z1(cvb cvbVar, int i) {
    }

    private final void a2(cvb cvbVar, int i) {
    }

    private final void b2(cvb cvbVar, int i) {
    }

    private final void c2(cvb cvbVar, int i) {
    }

    private final void d2(cvb cvbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, dv6 dv6Var) {
    }

    private final void w0(int i, dv6 dv6Var) {
    }

    private final void x0(int i, dv6 dv6Var) {
    }

    private final void y0(int i, dv6 dv6Var) {
    }

    private final void z0(int i, dv6 dv6Var) {
    }

    private final void A1(int i, ni8 ni8Var, ni8 ni8Var2) {
    }

    private final void s1(int i, ni8 ni8Var, ni8 ni8Var2) {
    }

    private final void u1(int i, ni8 ni8Var, ni8 ni8Var2) {
    }

    private final void w1(int i, ni8 ni8Var, ni8 ni8Var2) {
    }

    private final void y1(int i, ni8 ni8Var, ni8 ni8Var2) {
    }
}
