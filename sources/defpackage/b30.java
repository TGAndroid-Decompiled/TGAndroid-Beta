package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class b30 implements di8 {
    public final byte a;
    public final Object b;

    public b30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, ei8 ei8Var, ei8 ei8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(ru6 ru6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(ru6 ru6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(qub qubVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(n64 n64Var) {
        byte b = this.a;
    }

    @Override
    public final void F(n64 n64Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h30) obj).g(n64Var);
                return;
            case 1:
                tr9 tr9Var = (tr9) obj;
                cq9 cq9Var = tr9Var.m;
                cq9Var.b("preview player error: code=" + n64Var.a);
                tr9Var.h(n64Var);
                return;
            case 2:
                yc4.e("[RtmpStream] player error", n64Var);
                au9 au9Var = (au9) obj;
                au9Var.j.clear();
                b74 b74Var = au9Var.f;
                if (b74Var != null) {
                    b74Var.t();
                    au9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(rb9 rb9Var) {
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
                bic bicVar = (bic) this.b;
                if (!bicVar.I && i == 3) {
                    bicVar.I = true;
                    if (bicVar.H && bicVar.J) {
                        bicVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(qh8 qh8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(bi8 bi8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(ch7 ch7Var) {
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
                h30 h30Var = (h30) obj;
                y20 y20Var = h30Var.E;
                Handler handler = h30Var.i;
                if (h30Var.u != z) {
                    h30Var.u = z;
                    handler.removeCallbacks(y20Var);
                    if (z) {
                        handler.post(y20Var);
                    }
                    h30Var.f.getClass();
                    h30Var.m();
                    return;
                }
                return;
            case 1:
                tr9 tr9Var = (tr9) obj;
                if (tr9Var.b0 == 5) {
                    tr9Var.z(z);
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
    public final void a(xic xicVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                zt9 zt9Var = ((au9) this.b).g;
                if (zt9Var != null && (i = xicVar.a) > 0 && (i2 = xicVar.b) > 0) {
                    zt9Var.a(i, i2);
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
    public final void c(ci8 ci8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                q90 q90Var = (q90) this.b;
                ((lgb) q90Var.g).a();
                ((mgb) q90Var.h).a();
                ((ngb) q90Var.i).a();
                ((ogb) q90Var.j).a();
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
    public final void l(nz nzVar) {
        byte b = this.a;
    }

    @Override
    public final void m(t4c t4cVar) {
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
                tr9 tr9Var = (tr9) this.b;
                if (tr9Var.b0 == 5) {
                    ((r) tr9Var.d.b).o();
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
    public final void r(int i, ju6 ju6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        b74 b74Var;
        b74 b74Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                h30 h30Var = (h30) obj;
                if (i == 4 && h30Var.G == 5 && (b74Var = h30Var.A) != null) {
                    b74Var.k1(h30Var.r);
                    h30Var.A.V(false);
                    return;
                }
                return;
            case 1:
                tr9 tr9Var = (tr9) obj;
                tr9Var.m.b("preview playback state=" + i);
                if (tr9Var.b0 == 5 && i == 4 && (b74Var2 = tr9Var.X) != null) {
                    b74Var2.k1(tr9Var.L);
                    tr9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                au9 au9Var = (au9) obj;
                if (i == 4) {
                    z = true;
                }
                au9Var.l = z;
                if (au9Var.f != null) {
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
                    sb.append(au9Var.f.l0());
                    sb.append("/");
                    sb.append(au9Var.j.size());
                    sb.append(" +");
                    sb.append(au9Var.f.k());
                    sb.append(" ms");
                    au9Var.c(sb.toString());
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
    public final void x(w43 w43Var) {
        byte b = this.a;
    }

    @Override
    public final void z(w4c w4cVar) {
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

    private final void A0(ru6 ru6Var) {
    }

    private final void B0(ru6 ru6Var) {
    }

    private final void C0(ru6 ru6Var) {
    }

    private final void D0(ru6 ru6Var) {
    }

    private final void E0(ru6 ru6Var) {
    }

    private final void F0(ch7 ch7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(ch7 ch7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(ch7 ch7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(ch7 ch7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(ch7 ch7Var) {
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

    private final void O(bi8 bi8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(qh8 qh8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(bi8 bi8Var) {
    }

    private final void Q0(qh8 qh8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(bi8 bi8Var) {
    }

    private final void R0(qh8 qh8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(bi8 bi8Var) {
    }

    private final void S0(qh8 qh8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(bi8 bi8Var) {
    }

    private final void T0(qh8 qh8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(w43 w43Var) {
    }

    private final void U0(int i) {
    }

    private final void V(rb9 rb9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(w43 w43Var) {
    }

    private final void W0(int i) {
    }

    private final void X(rb9 rb9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(w43 w43Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(rb9 rb9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(w43 w43Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(rb9 rb9Var) {
    }

    private final void b1(n64 n64Var) {
    }

    private final void c0(w43 w43Var) {
    }

    private final void c1(n64 n64Var) {
    }

    private final void d0(rb9 rb9Var) {
    }

    private final void d1(n64 n64Var) {
    }

    private final void e0(ci8 ci8Var) {
    }

    private final void e1(n64 n64Var) {
    }

    private final void e2(t4c t4cVar) {
    }

    private final void f0(ci8 ci8Var) {
    }

    private final void f1(n64 n64Var) {
    }

    private final void f2(t4c t4cVar) {
    }

    private final void g0(ci8 ci8Var) {
    }

    private final void g1(n64 n64Var) {
    }

    private final void g2(t4c t4cVar) {
    }

    private final void h0(ci8 ci8Var) {
    }

    private final void h1(n64 n64Var) {
    }

    private final void h2(t4c t4cVar) {
    }

    private final void i(nz nzVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(t4c t4cVar) {
    }

    private final void j(nz nzVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(w4c w4cVar) {
    }

    private final void k(nz nzVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(w4c w4cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(w4c w4cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(ru6 ru6Var) {
    }

    private final void m2(w4c w4cVar) {
    }

    private final void n(nz nzVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(ru6 ru6Var) {
    }

    private final void n2(w4c w4cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(ru6 ru6Var) {
    }

    private final void o2(xic xicVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(ru6 ru6Var) {
    }

    private final void p2(xic xicVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(ru6 ru6Var) {
    }

    private final void q2(xic xicVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(xic xicVar) {
    }

    private final void s(nz nzVar) {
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

    private final void Z1(qub qubVar, int i) {
    }

    private final void a2(qub qubVar, int i) {
    }

    private final void b2(qub qubVar, int i) {
    }

    private final void c2(qub qubVar, int i) {
    }

    private final void d2(qub qubVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, ju6 ju6Var) {
    }

    private final void w0(int i, ju6 ju6Var) {
    }

    private final void x0(int i, ju6 ju6Var) {
    }

    private final void y0(int i, ju6 ju6Var) {
    }

    private final void z0(int i, ju6 ju6Var) {
    }

    private final void A1(int i, ei8 ei8Var, ei8 ei8Var2) {
    }

    private final void s1(int i, ei8 ei8Var, ei8 ei8Var2) {
    }

    private final void u1(int i, ei8 ei8Var, ei8 ei8Var2) {
    }

    private final void w1(int i, ei8 ei8Var, ei8 ei8Var2) {
    }

    private final void y1(int i, ei8 ei8Var, ei8 ei8Var2) {
    }
}
