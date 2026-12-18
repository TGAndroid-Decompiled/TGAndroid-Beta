package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class t40 implements pv8 {
    public final byte a;
    public final Object b;

    public t40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ykc ykcVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, qv8 qv8Var, qv8 qv8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(o57 o57Var) {
        byte b = this.a;
    }

    @Override
    public final void D(o57 o57Var) {
        byte b = this.a;
    }

    @Override
    public final void E(uac uacVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(dc4 dc4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(dc4 dc4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a50) obj).h(dc4Var);
                return;
            case 1:
                r5a r5aVar = (r5a) obj;
                r3a r3aVar = r5aVar.o;
                r3aVar.b("preview player error: code=" + dc4Var.a);
                r5aVar.k(dc4Var);
                return;
            case 2:
                pj4.e("[RtmpStream] player error", dc4Var);
                d8a d8aVar = (d8a) obj;
                d8aVar.j.clear();
                vc4 vc4Var = d8aVar.f;
                if (vc4Var != null) {
                    vc4Var.t();
                    d8aVar.f.d();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(hp9 hp9Var) {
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
                b0d b0dVar = (b0d) this.b;
                if (!b0dVar.L && i == 3) {
                    b0dVar.L = true;
                    if (b0dVar.K && b0dVar.M) {
                        b0dVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(bv8 bv8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(nv8 nv8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(es7 es7Var) {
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
                a50 a50Var = (a50) obj;
                r40 r40Var = a50Var.E;
                Handler handler = a50Var.i;
                if (a50Var.u != z) {
                    a50Var.u = z;
                    handler.removeCallbacks(r40Var);
                    if (z) {
                        handler.post(r40Var);
                    }
                    a50Var.f.getClass();
                    a50Var.n();
                    return;
                }
                return;
            case 1:
                r5a r5aVar = (r5a) obj;
                if (r5aVar.k0 == 5) {
                    r5aVar.H(z);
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
    public final void b(b1d b1dVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                c8a c8aVar = ((d8a) this.b).g;
                if (c8aVar != null && (i = b1dVar.a) > 0 && (i2 = b1dVar.b) > 0) {
                    c8aVar.a(i, i2);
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
    public final void d(ov8 ov8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                kb0 kb0Var = (kb0) this.b;
                ((tvb) kb0Var.g).a();
                ((uvb) kb0Var.h).a();
                ((vvb) kb0Var.i).a();
                ((wvb) kb0Var.j).a();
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
    public final void l(e10 e10Var) {
        byte b = this.a;
    }

    @Override
    public final void n(wkc wkcVar) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                r5a r5aVar = (r5a) this.b;
                if (r5aVar.k0 == 5) {
                    ((s) r5aVar.d.a).w();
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
    public final void s(int i, g57 g57Var) {
        byte b = this.a;
    }

    @Override
    public final void u(int i) {
        vc4 vc4Var;
        vc4 vc4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                a50 a50Var = (a50) obj;
                if (i == 4 && a50Var.G == 5 && (vc4Var = a50Var.A) != null) {
                    vc4Var.l1(a50Var.r);
                    a50Var.A.V(false);
                    return;
                }
                return;
            case 1:
                r5a r5aVar = (r5a) obj;
                r5aVar.o.b("preview playback state=" + i);
                if (r5aVar.k0 == 5 && i == 4 && (vc4Var2 = r5aVar.e0) != null) {
                    vc4Var2.l1(r5aVar.S);
                    r5aVar.e0.V(true);
                    return;
                }
                return;
            case 2:
                d8a d8aVar = (d8a) obj;
                if (i == 4) {
                    z = true;
                }
                d8aVar.l = z;
                if (d8aVar.f != null) {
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
                    sb.append(d8aVar.f.l0());
                    sb.append("/");
                    sb.append(d8aVar.j.size());
                    sb.append(" +");
                    sb.append(d8aVar.f.k());
                    sb.append(" ms");
                    d8aVar.a(sb.toString());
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
    public final void y(l83 l83Var) {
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

    private final void A0(o57 o57Var) {
    }

    private final void B0(o57 o57Var) {
    }

    private final void C0(o57 o57Var) {
    }

    private final void D0(o57 o57Var) {
    }

    private final void E0(o57 o57Var) {
    }

    private final void F0(es7 es7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(es7 es7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(es7 es7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(es7 es7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(es7 es7Var) {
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

    private final void O(nv8 nv8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(bv8 bv8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(nv8 nv8Var) {
    }

    private final void Q0(bv8 bv8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(nv8 nv8Var) {
    }

    private final void R0(bv8 bv8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(nv8 nv8Var) {
    }

    private final void S0(bv8 bv8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(nv8 nv8Var) {
    }

    private final void T0(bv8 bv8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(l83 l83Var) {
    }

    private final void U0(int i) {
    }

    private final void V(hp9 hp9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(l83 l83Var) {
    }

    private final void W0(int i) {
    }

    private final void X(hp9 hp9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(l83 l83Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(hp9 hp9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(e10 e10Var) {
    }

    private final void a0(l83 l83Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(hp9 hp9Var) {
    }

    private final void b1(dc4 dc4Var) {
    }

    private final void c0(l83 l83Var) {
    }

    private final void c1(dc4 dc4Var) {
    }

    private final void d0(hp9 hp9Var) {
    }

    private final void d1(dc4 dc4Var) {
    }

    private final void e0(ov8 ov8Var) {
    }

    private final void e1(dc4 dc4Var) {
    }

    private final void e2(wkc wkcVar) {
    }

    private final void f0(ov8 ov8Var) {
    }

    private final void f1(dc4 dc4Var) {
    }

    private final void f2(wkc wkcVar) {
    }

    private final void g0(ov8 ov8Var) {
    }

    private final void g1(dc4 dc4Var) {
    }

    private final void g2(wkc wkcVar) {
    }

    private final void h0(ov8 ov8Var) {
    }

    private final void h1(dc4 dc4Var) {
    }

    private final void h2(wkc wkcVar) {
    }

    private final void i(e10 e10Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(wkc wkcVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(ykc ykcVar) {
    }

    private final void k(e10 e10Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(ykc ykcVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(ykc ykcVar) {
    }

    private final void m(e10 e10Var) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(o57 o57Var) {
    }

    private final void m2(ykc ykcVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(o57 o57Var) {
    }

    private final void n2(ykc ykcVar) {
    }

    private final void o(e10 e10Var) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(o57 o57Var) {
    }

    private final void o2(b1d b1dVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(o57 o57Var) {
    }

    private final void p2(b1d b1dVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(o57 o57Var) {
    }

    private final void q2(b1d b1dVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(b1d b1dVar) {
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

    private final void Z1(uac uacVar, int i) {
    }

    private final void a2(uac uacVar, int i) {
    }

    private final void b2(uac uacVar, int i) {
    }

    private final void c2(uac uacVar, int i) {
    }

    private final void d2(uac uacVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, g57 g57Var) {
    }

    private final void w0(int i, g57 g57Var) {
    }

    private final void x0(int i, g57 g57Var) {
    }

    private final void y0(int i, g57 g57Var) {
    }

    private final void z0(int i, g57 g57Var) {
    }

    private final void A1(int i, qv8 qv8Var, qv8 qv8Var2) {
    }

    private final void s1(int i, qv8 qv8Var, qv8 qv8Var2) {
    }

    private final void u1(int i, qv8 qv8Var, qv8 qv8Var2) {
    }

    private final void w1(int i, qv8 qv8Var, qv8 qv8Var2) {
    }

    private final void y1(int i, qv8 qv8Var, qv8 qv8Var2) {
    }
}
