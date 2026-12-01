package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class l30 implements pk8 {
    public final byte a;
    public final Object b;

    public l30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, qk8 qk8Var, qk8 qk8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(rw6 rw6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(rw6 rw6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(cxb cxbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(l74 l74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(l74 l74Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((r30) obj).g(l74Var);
                return;
            case 1:
                cu9 cu9Var = (cu9) obj;
                ms9 ms9Var = cu9Var.m;
                ms9Var.b("preview player error: code=" + l74Var.a);
                cu9Var.h(l74Var);
                return;
            case 2:
                ae4.e("[RtmpStream] player error", l74Var);
                lw9 lw9Var = (lw9) obj;
                lw9Var.j.clear();
                z74 z74Var = lw9Var.f;
                if (z74Var != null) {
                    z74Var.t();
                    lw9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(ce9 ce9Var) {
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
                okc okcVar = (okc) this.b;
                if (!okcVar.I && i == 3) {
                    okcVar.I = true;
                    if (okcVar.H && okcVar.J) {
                        okcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(ck8 ck8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(nk8 nk8Var) {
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
                cu9 cu9Var = (cu9) obj;
                if (cu9Var.b0 == 5) {
                    cu9Var.z(z);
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
    public final void a(klc klcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                kw9 kw9Var = ((lw9) this.b).g;
                if (kw9Var != null && (i = klcVar.a) > 0 && (i2 = klcVar.b) > 0) {
                    kw9Var.a(i, i2);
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
    public final void c(ok8 ok8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                aa0 aa0Var = (aa0) this.b;
                ((xib) aa0Var.g).a();
                ((yib) aa0Var.h).a();
                ((zib) aa0Var.i).a();
                ((ajb) aa0Var.j).a();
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
    public final void m(f7c f7cVar) {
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
                cu9 cu9Var = (cu9) this.b;
                if (cu9Var.b0 == 5) {
                    ((r) cu9Var.d.b).o();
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
    public final void r(int i, jw6 jw6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        z74 z74Var;
        z74 z74Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                r30 r30Var = (r30) obj;
                if (i == 4 && r30Var.G == 5 && (z74Var = r30Var.A) != null) {
                    z74Var.k1(r30Var.r);
                    r30Var.A.V(false);
                    return;
                }
                return;
            case 1:
                cu9 cu9Var = (cu9) obj;
                cu9Var.m.b("preview playback state=" + i);
                if (cu9Var.b0 == 5 && i == 4 && (z74Var2 = cu9Var.X) != null) {
                    z74Var2.k1(cu9Var.L);
                    cu9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                lw9 lw9Var = (lw9) obj;
                if (i == 4) {
                    z = true;
                }
                lw9Var.l = z;
                if (lw9Var.f != null) {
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
                    sb.append(lw9Var.f.l0());
                    sb.append("/");
                    sb.append(lw9Var.j.size());
                    sb.append(" +");
                    sb.append(lw9Var.f.k());
                    sb.append(" ms");
                    lw9Var.c(sb.toString());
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
    public final void z(i7c i7cVar) {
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

    private final void A0(rw6 rw6Var) {
    }

    private final void B0(rw6 rw6Var) {
    }

    private final void C0(rw6 rw6Var) {
    }

    private final void D0(rw6 rw6Var) {
    }

    private final void E0(rw6 rw6Var) {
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

    private final void O(nk8 nk8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(ck8 ck8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(nk8 nk8Var) {
    }

    private final void Q0(ck8 ck8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(nk8 nk8Var) {
    }

    private final void R0(ck8 ck8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(nk8 nk8Var) {
    }

    private final void S0(ck8 ck8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(nk8 nk8Var) {
    }

    private final void T0(ck8 ck8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(t53 t53Var) {
    }

    private final void U0(int i) {
    }

    private final void V(ce9 ce9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(t53 t53Var) {
    }

    private final void W0(int i) {
    }

    private final void X(ce9 ce9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(t53 t53Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(ce9 ce9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(t53 t53Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(ce9 ce9Var) {
    }

    private final void b1(l74 l74Var) {
    }

    private final void c0(t53 t53Var) {
    }

    private final void c1(l74 l74Var) {
    }

    private final void d0(ce9 ce9Var) {
    }

    private final void d1(l74 l74Var) {
    }

    private final void e0(ok8 ok8Var) {
    }

    private final void e1(l74 l74Var) {
    }

    private final void e2(f7c f7cVar) {
    }

    private final void f0(ok8 ok8Var) {
    }

    private final void f1(l74 l74Var) {
    }

    private final void f2(f7c f7cVar) {
    }

    private final void g0(ok8 ok8Var) {
    }

    private final void g1(l74 l74Var) {
    }

    private final void g2(f7c f7cVar) {
    }

    private final void h(a00 a00Var) {
    }

    private final void h0(ok8 ok8Var) {
    }

    private final void h1(l74 l74Var) {
    }

    private final void h2(f7c f7cVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(f7c f7cVar) {
    }

    private final void j(a00 a00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(i7c i7cVar) {
    }

    private final void k(a00 a00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(i7c i7cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(i7c i7cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(rw6 rw6Var) {
    }

    private final void m2(i7c i7cVar) {
    }

    private final void n(a00 a00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(rw6 rw6Var) {
    }

    private final void n2(i7c i7cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(rw6 rw6Var) {
    }

    private final void o2(klc klcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(rw6 rw6Var) {
    }

    private final void p2(klc klcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(rw6 rw6Var) {
    }

    private final void q2(klc klcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(klc klcVar) {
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

    private final void Z1(cxb cxbVar, int i) {
    }

    private final void a2(cxb cxbVar, int i) {
    }

    private final void b2(cxb cxbVar, int i) {
    }

    private final void c2(cxb cxbVar, int i) {
    }

    private final void d2(cxb cxbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, jw6 jw6Var) {
    }

    private final void w0(int i, jw6 jw6Var) {
    }

    private final void x0(int i, jw6 jw6Var) {
    }

    private final void y0(int i, jw6 jw6Var) {
    }

    private final void z0(int i, jw6 jw6Var) {
    }

    private final void A1(int i, qk8 qk8Var, qk8 qk8Var2) {
    }

    private final void s1(int i, qk8 qk8Var, qk8 qk8Var2) {
    }

    private final void u1(int i, qk8 qk8Var, qk8 qk8Var2) {
    }

    private final void w1(int i, qk8 qk8Var, qk8 qk8Var2) {
    }

    private final void y1(int i, qk8 qk8Var, qk8 qk8Var2) {
    }
}
