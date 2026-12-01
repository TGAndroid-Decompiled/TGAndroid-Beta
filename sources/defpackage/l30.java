package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class l30 implements rk8 {
    public final byte a;
    public final Object b;

    public l30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, sk8 sk8Var, sk8 sk8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(qw6 qw6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(qw6 qw6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(exb exbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(k74 k74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(k74 k74Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((r30) obj).g(k74Var);
                return;
            case 1:
                du9 du9Var = (du9) obj;
                os9 os9Var = du9Var.m;
                os9Var.b("preview player error: code=" + k74Var.a);
                du9Var.h(k74Var);
                return;
            case 2:
                zd4.e("[RtmpStream] player error", k74Var);
                mw9 mw9Var = (mw9) obj;
                mw9Var.j.clear();
                y74 y74Var = mw9Var.f;
                if (y74Var != null) {
                    y74Var.t();
                    mw9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(de9 de9Var) {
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
                rkc rkcVar = (rkc) this.b;
                if (!rkcVar.I && i == 3) {
                    rkcVar.I = true;
                    if (rkcVar.H && rkcVar.J) {
                        rkcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(ek8 ek8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(pk8 pk8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(gj7 gj7Var) {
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
                r30 r30Var = (r30) obj;
                i30 i30Var = r30Var.E;
                Handler handler = r30Var.i;
                if (r30Var.u != z) {
                    r30Var.u = z;
                    handler.removeCallbacks(i30Var);
                    if (z) {
                        handler.post(i30Var);
                    }
                    r30Var.f.getClass();
                    r30Var.m();
                    return;
                }
                return;
            case 1:
                du9 du9Var = (du9) obj;
                if (du9Var.b0 == 5) {
                    du9Var.z(z);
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
    public final void a(nlc nlcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                lw9 lw9Var = ((mw9) this.b).g;
                if (lw9Var != null && (i = nlcVar.a) > 0 && (i2 = nlcVar.b) > 0) {
                    lw9Var.a(i, i2);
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
    public final void c(qk8 qk8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                aa0 aa0Var = (aa0) this.b;
                ((yib) aa0Var.g).a();
                ((zib) aa0Var.h).a();
                ((ajb) aa0Var.i).a();
                ((bjb) aa0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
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
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(a00 a00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(h7c h7cVar) {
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
                du9 du9Var = (du9) this.b;
                if (du9Var.b0 == 5) {
                    ((r) du9Var.d.b).o();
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
    public final void r(int i, iw6 iw6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        y74 y74Var;
        y74 y74Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                r30 r30Var = (r30) obj;
                if (i == 4 && r30Var.G == 5 && (y74Var = r30Var.A) != null) {
                    y74Var.k1(r30Var.r);
                    r30Var.A.V(false);
                    return;
                }
                return;
            case 1:
                du9 du9Var = (du9) obj;
                du9Var.m.b("preview playback state=" + i);
                if (du9Var.b0 == 5 && i == 4 && (y74Var2 = du9Var.X) != null) {
                    y74Var2.k1(du9Var.L);
                    du9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                mw9 mw9Var = (mw9) obj;
                if (i == 4) {
                    z = true;
                }
                mw9Var.l = z;
                if (mw9Var.f != null) {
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
                    sb.append(mw9Var.f.l0());
                    sb.append("/");
                    sb.append(mw9Var.j.size());
                    sb.append(" +");
                    sb.append(mw9Var.f.k());
                    sb.append(" ms");
                    mw9Var.c(sb.toString());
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
    public final void x(t53 t53Var) {
        byte b = this.a;
    }

    @Override
    public final void z(k7c k7cVar) {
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

    private final void A0(qw6 qw6Var) {
    }

    private final void B0(qw6 qw6Var) {
    }

    private final void C0(qw6 qw6Var) {
    }

    private final void D0(qw6 qw6Var) {
    }

    private final void E0(qw6 qw6Var) {
    }

    private final void F0(gj7 gj7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(gj7 gj7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(gj7 gj7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(gj7 gj7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(gj7 gj7Var) {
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

    private final void O(pk8 pk8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(ek8 ek8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(pk8 pk8Var) {
    }

    private final void Q0(ek8 ek8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(pk8 pk8Var) {
    }

    private final void R0(ek8 ek8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(pk8 pk8Var) {
    }

    private final void S0(ek8 ek8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(pk8 pk8Var) {
    }

    private final void T0(ek8 ek8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(t53 t53Var) {
    }

    private final void U0(int i) {
    }

    private final void V(de9 de9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(t53 t53Var) {
    }

    private final void W0(int i) {
    }

    private final void X(de9 de9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(t53 t53Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(de9 de9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(t53 t53Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(de9 de9Var) {
    }

    private final void b1(k74 k74Var) {
    }

    private final void c0(t53 t53Var) {
    }

    private final void c1(k74 k74Var) {
    }

    private final void d0(de9 de9Var) {
    }

    private final void d1(k74 k74Var) {
    }

    private final void e0(qk8 qk8Var) {
    }

    private final void e1(k74 k74Var) {
    }

    private final void e2(h7c h7cVar) {
    }

    private final void f0(qk8 qk8Var) {
    }

    private final void f1(k74 k74Var) {
    }

    private final void f2(h7c h7cVar) {
    }

    private final void g0(qk8 qk8Var) {
    }

    private final void g1(k74 k74Var) {
    }

    private final void g2(h7c h7cVar) {
    }

    private final void h(a00 a00Var) {
    }

    private final void h0(qk8 qk8Var) {
    }

    private final void h1(k74 k74Var) {
    }

    private final void h2(h7c h7cVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(h7c h7cVar) {
    }

    private final void j(a00 a00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(k7c k7cVar) {
    }

    private final void k(a00 a00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(k7c k7cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(k7c k7cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(qw6 qw6Var) {
    }

    private final void m2(k7c k7cVar) {
    }

    private final void n(a00 a00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(qw6 qw6Var) {
    }

    private final void n2(k7c k7cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(qw6 qw6Var) {
    }

    private final void o2(nlc nlcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(qw6 qw6Var) {
    }

    private final void p2(nlc nlcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(qw6 qw6Var) {
    }

    private final void q2(nlc nlcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(nlc nlcVar) {
    }

    private final void s(a00 a00Var) {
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

    private final void Z1(exb exbVar, int i) {
    }

    private final void a2(exb exbVar, int i) {
    }

    private final void b2(exb exbVar, int i) {
    }

    private final void c2(exb exbVar, int i) {
    }

    private final void d2(exb exbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, iw6 iw6Var) {
    }

    private final void w0(int i, iw6 iw6Var) {
    }

    private final void x0(int i, iw6 iw6Var) {
    }

    private final void y0(int i, iw6 iw6Var) {
    }

    private final void z0(int i, iw6 iw6Var) {
    }

    private final void A1(int i, sk8 sk8Var, sk8 sk8Var2) {
    }

    private final void s1(int i, sk8 sk8Var, sk8 sk8Var2) {
    }

    private final void u1(int i, sk8 sk8Var, sk8 sk8Var2) {
    }

    private final void w1(int i, sk8 sk8Var, sk8 sk8Var2) {
    }

    private final void y1(int i, sk8 sk8Var, sk8 sk8Var2) {
    }
}
