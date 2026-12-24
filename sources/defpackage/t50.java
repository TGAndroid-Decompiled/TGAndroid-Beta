package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class t50 implements cx8 {
    public final byte a;
    public final Object b;

    public t50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(cnc cncVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, dx8 dx8Var, dx8 dx8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(a77 a77Var) {
        byte b = this.a;
    }

    @Override
    public final void D(a77 a77Var) {
        byte b = this.a;
    }

    @Override
    public final void E(wcc wccVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(jd4 jd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(jd4 jd4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a60) obj).h(jd4Var);
                return;
            case 1:
                f7a f7aVar = (f7a) obj;
                g5a g5aVar = f7aVar.o;
                g5aVar.b("preview player error: code=" + jd4Var.a);
                f7aVar.k(jd4Var);
                return;
            case 2:
                tk4.e("[RtmpStream] player error", jd4Var);
                s9a s9aVar = (s9a) obj;
                s9aVar.j.clear();
                ae4 ae4Var = s9aVar.f;
                if (ae4Var != null) {
                    ae4Var.t();
                    s9aVar.f.d();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(zq9 zq9Var) {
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
                m2d m2dVar = (m2d) this.b;
                if (!m2dVar.L && i == 3) {
                    m2dVar.L = true;
                    if (m2dVar.K && m2dVar.M) {
                        m2dVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(ow8 ow8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(ax8 ax8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(qt7 qt7Var) {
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
                f7a f7aVar = (f7a) obj;
                if (f7aVar.k0 == 5) {
                    f7aVar.H(z);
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
    public final void b(l3d l3dVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                r9a r9aVar = ((s9a) this.b).g;
                if (r9aVar != null && (i = l3dVar.a) > 0 && (i2 = l3dVar.b) > 0) {
                    r9aVar.a(i, i2);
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
    public final void d(bx8 bx8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                kc0 kc0Var = (kc0) this.b;
                ((uxb) kc0Var.g).a();
                ((vxb) kc0Var.h).a();
                ((wxb) kc0Var.i).a();
                ((xxb) kc0Var.j).a();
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
    public final void n(anc ancVar) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                f7a f7aVar = (f7a) this.b;
                if (f7aVar.k0 == 5) {
                    ((s) f7aVar.d.b).w();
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
    public final void s(int i, s67 s67Var) {
        byte b = this.a;
    }

    @Override
    public final void u(int i) {
        ae4 ae4Var;
        ae4 ae4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                a60 a60Var = (a60) obj;
                if (i == 4 && a60Var.G == 5 && (ae4Var = a60Var.A) != null) {
                    ae4Var.l1(a60Var.r);
                    a60Var.A.V(false);
                    return;
                }
                return;
            case 1:
                f7a f7aVar = (f7a) obj;
                f7aVar.o.b("preview playback state=" + i);
                if (f7aVar.k0 == 5 && i == 4 && (ae4Var2 = f7aVar.e0) != null) {
                    ae4Var2.l1(f7aVar.S);
                    f7aVar.e0.V(true);
                    return;
                }
                return;
            case 2:
                s9a s9aVar = (s9a) obj;
                if (i == 4) {
                    z = true;
                }
                s9aVar.l = z;
                if (s9aVar.f != null) {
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
                    sb.append(s9aVar.f.l0());
                    sb.append("/");
                    sb.append(s9aVar.j.size());
                    sb.append(" +");
                    sb.append(s9aVar.f.k());
                    sb.append(" ms");
                    s9aVar.a(sb.toString());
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
    public final void y(p93 p93Var) {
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

    private final void A0(a77 a77Var) {
    }

    private final void B0(a77 a77Var) {
    }

    private final void C0(a77 a77Var) {
    }

    private final void D0(a77 a77Var) {
    }

    private final void E0(a77 a77Var) {
    }

    private final void F0(qt7 qt7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(qt7 qt7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(qt7 qt7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(qt7 qt7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(qt7 qt7Var) {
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

    private final void O(ax8 ax8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(ow8 ow8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(ax8 ax8Var) {
    }

    private final void Q0(ow8 ow8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(ax8 ax8Var) {
    }

    private final void R0(ow8 ow8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(ax8 ax8Var) {
    }

    private final void S0(ow8 ow8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(ax8 ax8Var) {
    }

    private final void T0(ow8 ow8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(p93 p93Var) {
    }

    private final void U0(int i) {
    }

    private final void V(zq9 zq9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(p93 p93Var) {
    }

    private final void W0(int i) {
    }

    private final void X(zq9 zq9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(p93 p93Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(zq9 zq9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(e20 e20Var) {
    }

    private final void a0(p93 p93Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(zq9 zq9Var) {
    }

    private final void b1(jd4 jd4Var) {
    }

    private final void c0(p93 p93Var) {
    }

    private final void c1(jd4 jd4Var) {
    }

    private final void d0(zq9 zq9Var) {
    }

    private final void d1(jd4 jd4Var) {
    }

    private final void e0(bx8 bx8Var) {
    }

    private final void e1(jd4 jd4Var) {
    }

    private final void e2(anc ancVar) {
    }

    private final void f0(bx8 bx8Var) {
    }

    private final void f1(jd4 jd4Var) {
    }

    private final void f2(anc ancVar) {
    }

    private final void g0(bx8 bx8Var) {
    }

    private final void g1(jd4 jd4Var) {
    }

    private final void g2(anc ancVar) {
    }

    private final void h0(bx8 bx8Var) {
    }

    private final void h1(jd4 jd4Var) {
    }

    private final void h2(anc ancVar) {
    }

    private final void i(e20 e20Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(anc ancVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(cnc cncVar) {
    }

    private final void k(e20 e20Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(cnc cncVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(cnc cncVar) {
    }

    private final void m(e20 e20Var) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(a77 a77Var) {
    }

    private final void m2(cnc cncVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(a77 a77Var) {
    }

    private final void n2(cnc cncVar) {
    }

    private final void o(e20 e20Var) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(a77 a77Var) {
    }

    private final void o2(l3d l3dVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(a77 a77Var) {
    }

    private final void p2(l3d l3dVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(a77 a77Var) {
    }

    private final void q2(l3d l3dVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(l3d l3dVar) {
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

    private final void Z1(wcc wccVar, int i) {
    }

    private final void a2(wcc wccVar, int i) {
    }

    private final void b2(wcc wccVar, int i) {
    }

    private final void c2(wcc wccVar, int i) {
    }

    private final void d2(wcc wccVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, s67 s67Var) {
    }

    private final void w0(int i, s67 s67Var) {
    }

    private final void x0(int i, s67 s67Var) {
    }

    private final void y0(int i, s67 s67Var) {
    }

    private final void z0(int i, s67 s67Var) {
    }

    private final void A1(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    private final void s1(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    private final void u1(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    private final void w1(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    private final void y1(int i, dx8 dx8Var, dx8 dx8Var2) {
    }
}
