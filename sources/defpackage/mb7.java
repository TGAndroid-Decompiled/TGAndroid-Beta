package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mb7 extends zvb {
    public final sb7 w0;

    public mb7(sb7 sb7Var) {
        this.w0 = sb7Var;
        this.g0 = sb7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, xa7 xa7Var) {
        vv1 vv1Var;
        xa7 xa7Var2;
        sb7 sb7Var = this.w0;
        mb7 mb7Var = sb7Var.e;
        int i3 = mb7Var.v - mb7Var.u;
        yb7 yb7Var = sb7Var.d0;
        if (i3 > ij7.s1(yb7Var.x).n4.W1.f()) {
            sb7Var.f();
            return;
        }
        bb7 bb7Var = yb7Var.d;
        bb7Var.e = mb7Var.u;
        bb7Var.f = mb7Var.v;
        xa7 a = sb7Var.a(xa7Var);
        if (a != null && ((vv1Var = yb7Var.d.d) == null || vv1Var.m || (xa7Var2 = vv1Var.a) == null || xa7Var2.f1() != a.f1())) {
            yb7Var.d.d = vv1.b(i, i2, a);
        }
        yb7Var.b();
        yb7Var.a(true);
    }

    @Override
    public final boolean a() {
        xa7 a;
        TLRPC.Message message;
        sb7 sb7Var = this.w0;
        if (sb7Var.a == 0 && (a = sb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        bb7 bb7Var = sb7Var.d0.d;
        if (bb7Var != null && bb7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        xa7 a;
        TLRPC.Message message;
        sb7 sb7Var = this.w0;
        int i = sb7Var.a;
        if (i == 0 && !sb7Var.d0.d.i) {
            if (i != 0 || (a = sb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || du9.c(sb7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final rxb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        cv cvVar = this.w0.f;
        if (cvVar != null) {
            cvVar.invalidate();
        }
    }

    @Override
    public final boolean y(xa7 xa7Var) {
        sb7 sb7Var = this.w0;
        if (sb7Var.a == 0 && !sb7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
