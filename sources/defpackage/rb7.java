package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rb7 extends iwb {
    public final xb7 w0;

    public rb7(xb7 xb7Var) {
        this.w0 = xb7Var;
        this.g0 = xb7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, bb7 bb7Var) {
        vv1 vv1Var;
        bb7 bb7Var2;
        xb7 xb7Var = this.w0;
        rb7 rb7Var = xb7Var.e;
        int i3 = rb7Var.v - rb7Var.u;
        dc7 dc7Var = xb7Var.d0;
        if (i3 > mj7.s1(dc7Var.x).n4.W1.f()) {
            xb7Var.f();
            return;
        }
        fb7 fb7Var = dc7Var.d;
        fb7Var.e = rb7Var.u;
        fb7Var.f = rb7Var.v;
        bb7 a = xb7Var.a(bb7Var);
        if (a != null && ((vv1Var = dc7Var.d.d) == null || vv1Var.m || (bb7Var2 = vv1Var.a) == null || bb7Var2.f1() != a.f1())) {
            dc7Var.d.d = vv1.b(i, i2, a);
        }
        dc7Var.b();
        dc7Var.a(true);
    }

    @Override
    public final boolean a() {
        bb7 a;
        TLRPC.Message message;
        xb7 xb7Var = this.w0;
        if (xb7Var.a == 0 && (a = xb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        fb7 fb7Var = xb7Var.d0.d;
        if (fb7Var != null && fb7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        bb7 a;
        TLRPC.Message message;
        xb7 xb7Var = this.w0;
        int i = xb7Var.a;
        if (i == 0 && !xb7Var.d0.d.i) {
            if (i != 0 || (a = xb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || hu9.c(xb7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final ayb p() {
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
    public final boolean y(bb7 bb7Var) {
        xb7 xb7Var = this.w0;
        if (xb7Var.a == 0 && !xb7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
