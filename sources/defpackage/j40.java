package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class j40 implements oq8 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, pq8 pq8Var, pq8 pq8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(x07 x07Var) {
        byte b = this.a;
    }

    @Override
    public final void C(x07 x07Var) {
        byte b = this.a;
    }

    @Override
    public final void D(y4c y4cVar, int i) {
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
                c0a c0aVar = (c0a) obj;
                oy9 oy9Var = c0aVar.m;
                oy9Var.b("preview player error: code=" + a94Var.a);
                c0aVar.h(a94Var);
                return;
            case 2:
                zf4.e("[RtmpStream] player error", a94Var);
                k2a k2aVar = (k2a) obj;
                k2aVar.j.clear();
                o94 o94Var = k2aVar.f;
                if (o94Var != null) {
                    o94Var.t();
                    k2aVar.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(gk9 gk9Var) {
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
                ctc ctcVar = (ctc) this.b;
                if (!ctcVar.I && i == 3) {
                    ctcVar.I = true;
                    if (ctcVar.H && ctcVar.J) {
                        ctcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(bq8 bq8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(mq8 mq8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(pn7 pn7Var) {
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
                c0a c0aVar = (c0a) obj;
                if (c0aVar.b0 == 5) {
                    c0aVar.z(z);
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
    public final void b(buc bucVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                j2a j2aVar = ((k2a) this.b).g;
                if (j2aVar != null && (i = bucVar.a) > 0 && (i2 = bucVar.b) > 0) {
                    j2aVar.a(i, i2);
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
    public final void d(nq8 nq8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                za0 za0Var = (za0) this.b;
                ((aqb) za0Var.g).a();
                ((bqb) za0Var.h).a();
                ((cqb) za0Var.i).a();
                ((dqb) za0Var.j).a();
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
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(z00 z00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(bfc bfcVar) {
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
                c0a c0aVar = (c0a) this.b;
                if (c0aVar.b0 == 5) {
                    ((r) c0aVar.d.b).o();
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
    public final void r(int i, p07 p07Var) {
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
                c0a c0aVar = (c0a) obj;
                c0aVar.m.b("preview playback state=" + i);
                if (c0aVar.b0 == 5 && i == 4 && (o94Var2 = c0aVar.X) != null) {
                    o94Var2.k1(c0aVar.L);
                    c0aVar.X.V(true);
                    return;
                }
                return;
            case 2:
                k2a k2aVar = (k2a) obj;
                if (i == 4) {
                    z = true;
                }
                k2aVar.l = z;
                if (k2aVar.f != null) {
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
                    sb.append(k2aVar.f.l0());
                    sb.append("/");
                    sb.append(k2aVar.j.size());
                    sb.append(" +");
                    sb.append(k2aVar.f.k());
                    sb.append(" ms");
                    k2aVar.a(sb.toString());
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
    public final void x(d73 d73Var) {
        byte b = this.a;
    }

    @Override
    public final void z(dfc dfcVar) {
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

    private final void A0(x07 x07Var) {
    }

    private final void B0(x07 x07Var) {
    }

    private final void C0(x07 x07Var) {
    }

    private final void D0(x07 x07Var) {
    }

    private final void E0(x07 x07Var) {
    }

    private final void F0(pn7 pn7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(pn7 pn7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(pn7 pn7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(pn7 pn7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(pn7 pn7Var) {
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

    private final void O(mq8 mq8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(bq8 bq8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(mq8 mq8Var) {
    }

    private final void Q0(bq8 bq8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(mq8 mq8Var) {
    }

    private final void R0(bq8 bq8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(mq8 mq8Var) {
    }

    private final void S0(bq8 bq8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(mq8 mq8Var) {
    }

    private final void T0(bq8 bq8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(d73 d73Var) {
    }

    private final void U0(int i) {
    }

    private final void V(gk9 gk9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(d73 d73Var) {
    }

    private final void W0(int i) {
    }

    private final void X(gk9 gk9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(d73 d73Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(gk9 gk9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(z00 z00Var) {
    }

    private final void a0(d73 d73Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(gk9 gk9Var) {
    }

    private final void b1(a94 a94Var) {
    }

    private final void c0(d73 d73Var) {
    }

    private final void c1(a94 a94Var) {
    }

    private final void d0(gk9 gk9Var) {
    }

    private final void d1(a94 a94Var) {
    }

    private final void e0(nq8 nq8Var) {
    }

    private final void e1(a94 a94Var) {
    }

    private final void e2(bfc bfcVar) {
    }

    private final void f0(nq8 nq8Var) {
    }

    private final void f1(a94 a94Var) {
    }

    private final void f2(bfc bfcVar) {
    }

    private final void g0(nq8 nq8Var) {
    }

    private final void g1(a94 a94Var) {
    }

    private final void g2(bfc bfcVar) {
    }

    private final void h0(nq8 nq8Var) {
    }

    private final void h1(a94 a94Var) {
    }

    private final void h2(bfc bfcVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(bfc bfcVar) {
    }

    private final void j(z00 z00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(dfc dfcVar) {
    }

    private final void k(z00 z00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(dfc dfcVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(dfc dfcVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(x07 x07Var) {
    }

    private final void m2(dfc dfcVar) {
    }

    private final void n(z00 z00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(x07 x07Var) {
    }

    private final void n2(dfc dfcVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(x07 x07Var) {
    }

    private final void o2(buc bucVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(x07 x07Var) {
    }

    private final void p2(buc bucVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(x07 x07Var) {
    }

    private final void q2(buc bucVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(buc bucVar) {
    }

    private final void s(z00 z00Var) {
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

    private final void Z1(y4c y4cVar, int i) {
    }

    private final void a2(y4c y4cVar, int i) {
    }

    private final void b2(y4c y4cVar, int i) {
    }

    private final void c2(y4c y4cVar, int i) {
    }

    private final void d2(y4c y4cVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, p07 p07Var) {
    }

    private final void w0(int i, p07 p07Var) {
    }

    private final void x0(int i, p07 p07Var) {
    }

    private final void y0(int i, p07 p07Var) {
    }

    private final void z0(int i, p07 p07Var) {
    }

    private final void A1(int i, pq8 pq8Var, pq8 pq8Var2) {
    }

    private final void s1(int i, pq8 pq8Var, pq8 pq8Var2) {
    }

    private final void u1(int i, pq8 pq8Var, pq8 pq8Var2) {
    }

    private final void w1(int i, pq8 pq8Var, pq8 pq8Var2) {
    }

    private final void y1(int i, pq8 pq8Var, pq8 pq8Var2) {
    }
}
