package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements so8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, to8 to8Var, to8 to8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(pz6 pz6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(pz6 pz6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(a2c a2cVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(a94 a94Var) {
        byte b = this.a;
    }

    @Override
    public final void F(a94 a94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q40) obj).h(a94Var);
                return;
            case 1:
                cy9 cy9Var = (cy9) obj;
                nw9 nw9Var = cy9Var.m;
                nw9Var.b("preview player error: code=" + a94Var.a);
                cy9Var.h(a94Var);
                return;
            case 2:
                zf4.e("[RtmpStream] player error", a94Var);
                l0a l0aVar = (l0a) obj;
                l0aVar.j.clear();
                o94 o94Var = l0aVar.f;
                if (o94Var != null) {
                    o94Var.t();
                    l0aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(fi9 fi9Var) {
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
                mpc mpcVar = (mpc) this.b;
                if (!mpcVar.I && i == 3) {
                    mpcVar.I = true;
                    if (mpcVar.H && mpcVar.J) {
                        mpcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(fo8 fo8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(qo8 qo8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(hm7 hm7Var) {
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
                cy9 cy9Var = (cy9) obj;
                if (cy9Var.b0 == 5) {
                    cy9Var.z(z);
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
    public final void b(iqc iqcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                k0a k0aVar = ((l0a) this.b).g;
                if (k0aVar != null && (i = iqcVar.a) > 0 && (i2 = iqcVar.b) > 0) {
                    k0aVar.a(i, i2);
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
    public final void d(ro8 ro8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                za0 za0Var = (za0) this.b;
                ((pnb) za0Var.g).a();
                ((qnb) za0Var.h).a();
                ((rnb) za0Var.i).a();
                ((snb) za0Var.j).a();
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
    public final void m(bcc bccVar) {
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
                cy9 cy9Var = (cy9) this.b;
                if (cy9Var.b0 == 5) {
                    ((r) cy9Var.d.b).o();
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
    public final void r(int i, hz6 hz6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        o94 o94Var;
        o94 o94Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                q40 q40Var = (q40) obj;
                if (i == 4 && q40Var.G == 5 && (o94Var = q40Var.A) != null) {
                    o94Var.k1(q40Var.r);
                    q40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                cy9 cy9Var = (cy9) obj;
                cy9Var.m.b("preview playback state=" + i);
                if (cy9Var.b0 == 5 && i == 4 && (o94Var2 = cy9Var.X) != null) {
                    o94Var2.k1(cy9Var.L);
                    cy9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                l0a l0aVar = (l0a) obj;
                if (i == 4) {
                    z = true;
                }
                l0aVar.l = z;
                if (l0aVar.f != null) {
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
                    sb.append(l0aVar.f.l0());
                    sb.append("/");
                    sb.append(l0aVar.j.size());
                    sb.append(" +");
                    sb.append(l0aVar.f.n());
                    sb.append(" ms");
                    l0aVar.a(sb.toString());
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
    public final void z(ecc eccVar) {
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

    private final void A0(pz6 pz6Var) {
    }

    private final void B0(pz6 pz6Var) {
    }

    private final void C0(pz6 pz6Var) {
    }

    private final void D0(pz6 pz6Var) {
    }

    private final void E0(pz6 pz6Var) {
    }

    private final void F0(hm7 hm7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(hm7 hm7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(hm7 hm7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(hm7 hm7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(hm7 hm7Var) {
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

    private final void O(qo8 qo8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(fo8 fo8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(qo8 qo8Var) {
    }

    private final void Q0(fo8 fo8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(qo8 qo8Var) {
    }

    private final void R0(fo8 fo8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(qo8 qo8Var) {
    }

    private final void S0(fo8 fo8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(qo8 qo8Var) {
    }

    private final void T0(fo8 fo8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(i73 i73Var) {
    }

    private final void U0(int i) {
    }

    private final void V(fi9 fi9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(i73 i73Var) {
    }

    private final void W0(int i) {
    }

    private final void X(fi9 fi9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(i73 i73Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(fi9 fi9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(y00 y00Var) {
    }

    private final void a0(i73 i73Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(fi9 fi9Var) {
    }

    private final void b1(a94 a94Var) {
    }

    private final void c0(i73 i73Var) {
    }

    private final void c1(a94 a94Var) {
    }

    private final void d0(fi9 fi9Var) {
    }

    private final void d1(a94 a94Var) {
    }

    private final void e0(ro8 ro8Var) {
    }

    private final void e1(a94 a94Var) {
    }

    private final void e2(bcc bccVar) {
    }

    private final void f0(ro8 ro8Var) {
    }

    private final void f1(a94 a94Var) {
    }

    private final void f2(bcc bccVar) {
    }

    private final void g0(ro8 ro8Var) {
    }

    private final void g1(a94 a94Var) {
    }

    private final void g2(bcc bccVar) {
    }

    private final void h0(ro8 ro8Var) {
    }

    private final void h1(a94 a94Var) {
    }

    private final void h2(bcc bccVar) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(bcc bccVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(ecc eccVar) {
    }

    private final void k(y00 y00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(ecc eccVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(ecc eccVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(pz6 pz6Var) {
    }

    private final void m2(ecc eccVar) {
    }

    private final void n(y00 y00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(pz6 pz6Var) {
    }

    private final void n2(ecc eccVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(pz6 pz6Var) {
    }

    private final void o2(iqc iqcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(pz6 pz6Var) {
    }

    private final void p2(iqc iqcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(pz6 pz6Var) {
    }

    private final void q2(iqc iqcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(iqc iqcVar) {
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

    private final void Z1(a2c a2cVar, int i) {
    }

    private final void a2(a2c a2cVar, int i) {
    }

    private final void b2(a2c a2cVar, int i) {
    }

    private final void c2(a2c a2cVar, int i) {
    }

    private final void d2(a2c a2cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, hz6 hz6Var) {
    }

    private final void w0(int i, hz6 hz6Var) {
    }

    private final void x0(int i, hz6 hz6Var) {
    }

    private final void y0(int i, hz6 hz6Var) {
    }

    private final void z0(int i, hz6 hz6Var) {
    }

    private final void A1(int i, to8 to8Var, to8 to8Var2) {
    }

    private final void s1(int i, to8 to8Var, to8 to8Var2) {
    }

    private final void u1(int i, to8 to8Var, to8 to8Var2) {
    }

    private final void w1(int i, to8 to8Var, to8 to8Var2) {
    }

    private final void y1(int i, to8 to8Var, to8 to8Var2) {
    }
}
