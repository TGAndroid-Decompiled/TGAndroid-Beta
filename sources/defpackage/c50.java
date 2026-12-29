package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class c50 implements fq8 {
    public final byte a;
    public final Object b;

    public c50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(l0f l0fVar) {
        byte b = this.a;
    }

    @Override
    public final void B(int i, gq8 gq8Var, gq8 gq8Var2) {
        byte b = this.a;
    }

    @Override
    public final void C(c17 c17Var) {
        byte b = this.a;
    }

    @Override
    public final void D(c17 c17Var) {
        byte b = this.a;
    }

    @Override
    public final void E(dqe dqeVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void F(o94 o94Var) {
        byte b = this.a;
    }

    @Override
    public final void G(o94 o94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j50) obj).h(o94Var);
                return;
            case 1:
                iz9 iz9Var = (iz9) obj;
                lx9 lx9Var = iz9Var.o;
                lx9Var.b("preview player error: code=" + o94Var.a);
                if (iz9Var.l0 != 5) {
                    iz9Var.l(o94Var);
                    return;
                }
                iz9Var.B();
                iz9Var.d.getClass();
                iz9Var.v();
                return;
            case 2:
                ug4.e("[RtmpStream] player error", o94Var);
                p1a p1aVar = (p1a) obj;
                p1aVar.j.clear();
                fa4 fa4Var = p1aVar.f;
                if (fa4Var != null) {
                    fa4Var.t();
                    p1aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void H(gj9 gj9Var) {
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
                yff yffVar = (yff) this.b;
                if (!yffVar.L && i == 3) {
                    yffVar.L = true;
                    if (yffVar.K && yffVar.M) {
                        yffVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(rp8 rp8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(dq8 dq8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(on7 on7Var) {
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
                iz9 iz9Var = (iz9) obj;
                if (iz9Var.l0 == 5) {
                    iz9Var.J(z);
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
    public final void e(ahf ahfVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                o1a o1aVar = ((p1a) this.b).g;
                if (o1aVar != null && (i = ahfVar.a) > 0 && (i2 = ahfVar.b) > 0) {
                    o1aVar.a(i, i2);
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
    public final void i(eq8 eq8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                sb0 sb0Var = (sb0) this.b;
                ((znb) sb0Var.g).a();
                ((aob) sb0Var.h).a();
                ((bob) sb0Var.i).a();
                ((cob) sb0Var.j).a();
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
    public final void m(j0f j0fVar) {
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
                iz9 iz9Var = (iz9) this.b;
                if (iz9Var.l0 == 5) {
                    s sVar = (s) iz9Var.d.a;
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
    public final void r(int i, u07 u07Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        fa4 fa4Var;
        fa4 fa4Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                j50 j50Var = (j50) obj;
                if (i == 4 && j50Var.G == 5 && (fa4Var = j50Var.A) != null) {
                    fa4Var.l1(j50Var.r);
                    j50Var.A.V(false);
                    return;
                }
                return;
            case 1:
                iz9 iz9Var = (iz9) obj;
                iz9Var.o.b("preview playback state=" + i);
                if (iz9Var.l0 == 5 && i == 4 && (fa4Var2 = iz9Var.e0) != null) {
                    fa4Var2.l1(iz9Var.S);
                    iz9Var.e0.V(true);
                    return;
                }
                return;
            case 2:
                p1a p1aVar = (p1a) obj;
                if (i == 4) {
                    z = true;
                }
                p1aVar.l = z;
                if (p1aVar.f != null) {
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
                    sb.append(p1aVar.f.l0());
                    sb.append("/");
                    sb.append(p1aVar.j.size());
                    sb.append(" +");
                    sb.append(p1aVar.f.k());
                    sb.append(" ms");
                    p1aVar.a(sb.toString());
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
    public final void y(l63 l63Var) {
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

    private final void A0(c17 c17Var) {
    }

    private final void B0(c17 c17Var) {
    }

    private final void C0(c17 c17Var) {
    }

    private final void D0(c17 c17Var) {
    }

    private final void E0(c17 c17Var) {
    }

    private final void F0(on7 on7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(on7 on7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(on7 on7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(on7 on7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(on7 on7Var) {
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

    private final void O(dq8 dq8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(rp8 rp8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(dq8 dq8Var) {
    }

    private final void Q0(rp8 rp8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(dq8 dq8Var) {
    }

    private final void R0(rp8 rp8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(dq8 dq8Var) {
    }

    private final void S0(rp8 rp8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(dq8 dq8Var) {
    }

    private final void T0(rp8 rp8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(l63 l63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(gj9 gj9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(l63 l63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(gj9 gj9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(l63 l63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(gj9 gj9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(n10 n10Var) {
    }

    private final void a0(l63 l63Var) {
    }

    private final void a1(int i) {
    }

    private final void b(n10 n10Var) {
    }

    private final void b0(gj9 gj9Var) {
    }

    private final void b1(o94 o94Var) {
    }

    private final void c0(l63 l63Var) {
    }

    private final void c1(o94 o94Var) {
    }

    private final void d(n10 n10Var) {
    }

    private final void d0(gj9 gj9Var) {
    }

    private final void d1(o94 o94Var) {
    }

    private final void e0(eq8 eq8Var) {
    }

    private final void e1(o94 o94Var) {
    }

    private final void e2(j0f j0fVar) {
    }

    private final void f0(eq8 eq8Var) {
    }

    private final void f1(o94 o94Var) {
    }

    private final void f2(j0f j0fVar) {
    }

    private final void g0(eq8 eq8Var) {
    }

    private final void g1(o94 o94Var) {
    }

    private final void g2(j0f j0fVar) {
    }

    private final void h0(eq8 eq8Var) {
    }

    private final void h1(o94 o94Var) {
    }

    private final void h2(j0f j0fVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(j0f j0fVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(l0f l0fVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(l0f l0fVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(l0f l0fVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(c17 c17Var) {
    }

    private final void m2(l0f l0fVar) {
    }

    private final void n(n10 n10Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(c17 c17Var) {
    }

    private final void n2(l0f l0fVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(c17 c17Var) {
    }

    private final void o2(ahf ahfVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(c17 c17Var) {
    }

    private final void p2(ahf ahfVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(c17 c17Var) {
    }

    private final void q2(ahf ahfVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(ahf ahfVar) {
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

    private final void Z1(dqe dqeVar, int i) {
    }

    private final void a2(dqe dqeVar, int i) {
    }

    private final void b2(dqe dqeVar, int i) {
    }

    private final void c2(dqe dqeVar, int i) {
    }

    private final void d2(dqe dqeVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, u07 u07Var) {
    }

    private final void w0(int i, u07 u07Var) {
    }

    private final void x0(int i, u07 u07Var) {
    }

    private final void y0(int i, u07 u07Var) {
    }

    private final void z0(int i, u07 u07Var) {
    }

    private final void A1(int i, gq8 gq8Var, gq8 gq8Var2) {
    }

    private final void s1(int i, gq8 gq8Var, gq8 gq8Var2) {
    }

    private final void u1(int i, gq8 gq8Var, gq8 gq8Var2) {
    }

    private final void w1(int i, gq8 gq8Var, gq8 gq8Var2) {
    }

    private final void y1(int i, gq8 gq8Var, gq8 gq8Var2) {
    }
}
