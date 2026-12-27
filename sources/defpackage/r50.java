package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class r50 implements xw8 {
    public final byte a;
    public final Object b;

    public r50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(g6e g6eVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, yw8 yw8Var, yw8 yw8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(t67 t67Var) {
        byte b = this.a;
    }

    @Override
    public final void D(t67 t67Var) {
        byte b = this.a;
    }

    @Override
    public final void E(awd awdVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(cd4 cd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(cd4 cd4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y50) obj).h(cd4Var);
                return;
            case 1:
                y6a y6aVar = (y6a) obj;
                z4a z4aVar = y6aVar.o;
                z4aVar.b("preview player error: code=" + cd4Var.a);
                if (y6aVar.l0 != 5) {
                    y6aVar.l(cd4Var);
                    return;
                }
                y6aVar.B();
                y6aVar.d.getClass();
                y6aVar.v();
                return;
            case 2:
                mk4.e("[RtmpStream] player error", cd4Var);
                l9a l9aVar = (l9a) obj;
                l9aVar.j.clear();
                td4 td4Var = l9aVar.f;
                if (td4Var != null) {
                    td4Var.t();
                    l9aVar.f.d();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(tq9 tq9Var) {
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
                rle rleVar = (rle) this.b;
                if (!rleVar.L && i == 3) {
                    rleVar.L = true;
                    if (rleVar.K && rleVar.M) {
                        rleVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(jw8 jw8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(vw8 vw8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(mt7 mt7Var) {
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
                y50 y50Var = (y50) obj;
                p50 p50Var = y50Var.E;
                Handler handler = y50Var.i;
                if (y50Var.u != z) {
                    y50Var.u = z;
                    handler.removeCallbacks(p50Var);
                    if (z) {
                        handler.post(p50Var);
                    }
                    y50Var.f.getClass();
                    y50Var.n();
                    return;
                }
                return;
            case 1:
                y6a y6aVar = (y6a) obj;
                if (y6aVar.l0 == 5) {
                    y6aVar.J(z);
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
    public final void b(rme rmeVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                k9a k9aVar = ((l9a) this.b).g;
                if (k9aVar != null && (i = rmeVar.a) > 0 && (i2 = rmeVar.b) > 0) {
                    k9aVar.a(i, i2);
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
    public final void d(ww8 ww8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                ic0 ic0Var = (ic0) this.b;
                ((nxb) ic0Var.g).a();
                ((oxb) ic0Var.h).a();
                ((pxb) ic0Var.i).a();
                ((qxb) ic0Var.j).a();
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
    public final void k(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(c20 c20Var) {
        byte b = this.a;
    }

    @Override
    public final void n(e6e e6eVar) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                y6a y6aVar = (y6a) this.b;
                if (y6aVar.l0 == 5) {
                    s sVar = (s) y6aVar.d.b;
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
    public final void s(int i, l67 l67Var) {
        byte b = this.a;
    }

    @Override
    public final void u(int i) {
        td4 td4Var;
        td4 td4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                y50 y50Var = (y50) obj;
                if (i == 4 && y50Var.G == 5 && (td4Var = y50Var.A) != null) {
                    td4Var.l1(y50Var.r);
                    y50Var.A.V(false);
                    return;
                }
                return;
            case 1:
                y6a y6aVar = (y6a) obj;
                y6aVar.o.b("preview playback state=" + i);
                if (y6aVar.l0 == 5 && i == 4 && (td4Var2 = y6aVar.e0) != null) {
                    td4Var2.l1(y6aVar.S);
                    y6aVar.e0.V(true);
                    return;
                }
                return;
            case 2:
                l9a l9aVar = (l9a) obj;
                if (i == 4) {
                    z = true;
                }
                l9aVar.l = z;
                if (l9aVar.f != null) {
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
                    sb.append(l9aVar.f.l0());
                    sb.append("/");
                    sb.append(l9aVar.j.size());
                    sb.append(" +");
                    sb.append(l9aVar.f.j());
                    sb.append(" ms");
                    l9aVar.a(sb.toString());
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
    public final void y(g93 g93Var) {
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

    private final void A0(t67 t67Var) {
    }

    private final void B0(t67 t67Var) {
    }

    private final void C0(t67 t67Var) {
    }

    private final void D0(t67 t67Var) {
    }

    private final void E0(t67 t67Var) {
    }

    private final void F0(mt7 mt7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(mt7 mt7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(mt7 mt7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(mt7 mt7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(mt7 mt7Var) {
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

    private final void O(vw8 vw8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(jw8 jw8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(vw8 vw8Var) {
    }

    private final void Q0(jw8 jw8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(vw8 vw8Var) {
    }

    private final void R0(jw8 jw8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(vw8 vw8Var) {
    }

    private final void S0(jw8 jw8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(vw8 vw8Var) {
    }

    private final void T0(jw8 jw8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(g93 g93Var) {
    }

    private final void U0(int i) {
    }

    private final void V(tq9 tq9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(g93 g93Var) {
    }

    private final void W0(int i) {
    }

    private final void X(tq9 tq9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(g93 g93Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(tq9 tq9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(c20 c20Var) {
    }

    private final void a0(g93 g93Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(tq9 tq9Var) {
    }

    private final void b1(cd4 cd4Var) {
    }

    private final void c0(g93 g93Var) {
    }

    private final void c1(cd4 cd4Var) {
    }

    private final void d0(tq9 tq9Var) {
    }

    private final void d1(cd4 cd4Var) {
    }

    private final void e0(ww8 ww8Var) {
    }

    private final void e1(cd4 cd4Var) {
    }

    private final void e2(e6e e6eVar) {
    }

    private final void f0(ww8 ww8Var) {
    }

    private final void f1(cd4 cd4Var) {
    }

    private final void f2(e6e e6eVar) {
    }

    private final void g0(ww8 ww8Var) {
    }

    private final void g1(cd4 cd4Var) {
    }

    private final void g2(e6e e6eVar) {
    }

    private final void h0(ww8 ww8Var) {
    }

    private final void h1(cd4 cd4Var) {
    }

    private final void h2(e6e e6eVar) {
    }

    private final void i(c20 c20Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(e6e e6eVar) {
    }

    private final void j(c20 c20Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(g6e g6eVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(g6e g6eVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(g6e g6eVar) {
    }

    private final void m(c20 c20Var) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(t67 t67Var) {
    }

    private final void m2(g6e g6eVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(t67 t67Var) {
    }

    private final void n2(g6e g6eVar) {
    }

    private final void o(c20 c20Var) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(t67 t67Var) {
    }

    private final void o2(rme rmeVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(t67 t67Var) {
    }

    private final void p2(rme rmeVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(t67 t67Var) {
    }

    private final void q2(rme rmeVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(rme rmeVar) {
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

    private final void Z1(awd awdVar, int i) {
    }

    private final void a2(awd awdVar, int i) {
    }

    private final void b2(awd awdVar, int i) {
    }

    private final void c2(awd awdVar, int i) {
    }

    private final void d2(awd awdVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, l67 l67Var) {
    }

    private final void w0(int i, l67 l67Var) {
    }

    private final void x0(int i, l67 l67Var) {
    }

    private final void y0(int i, l67 l67Var) {
    }

    private final void z0(int i, l67 l67Var) {
    }

    private final void A1(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    private final void s1(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    private final void u1(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    private final void w1(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    private final void y1(int i, yw8 yw8Var, yw8 yw8Var2) {
    }
}
