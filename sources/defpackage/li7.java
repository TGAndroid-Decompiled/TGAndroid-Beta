package defpackage;

import org.telegram.tgnet.TLRPC;
public final class li7 extends rpd {
    public final ri7 w0;

    public li7(ri7 ri7Var) {
        this.w0 = ri7Var;
        this.g0 = ri7Var.g0.J;
    }

    @Override
    public final void H(int i, int i2, vh7 vh7Var) {
        gx1 gx1Var;
        vh7 vh7Var2;
        ri7 ri7Var = this.w0;
        li7 li7Var = ri7Var.e;
        int i3 = li7Var.v - li7Var.u;
        xi7 xi7Var = ri7Var.g0;
        if (i3 > kq7.w1(xi7Var.x).r4.e2.f()) {
            ri7Var.f();
            return;
        }
        zh7 zh7Var = xi7Var.d;
        zh7Var.e = li7Var.u;
        zh7Var.f = li7Var.v;
        vh7 a = ri7Var.a(vh7Var);
        if (a != null && ((gx1Var = xi7Var.d.d) == null || gx1Var.m || (vh7Var2 = gx1Var.a) == null || vh7Var2.i1() != a.i1())) {
            xi7Var.d.d = gx1.b(i, i2, a);
        }
        xi7Var.b();
        xi7Var.a(true);
    }

    @Override
    public final boolean a() {
        vh7 a;
        TLRPC.Message message;
        ri7 ri7Var = this.w0;
        if (ri7Var.a == 0 && (a = ri7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        zh7 zh7Var = ri7Var.g0.d;
        if (zh7Var != null && zh7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        vh7 a;
        TLRPC.Message message;
        ri7 ri7Var = this.w0;
        int i = ri7Var.a;
        if (i == 0 && !ri7Var.g0.d.i) {
            if (i != 0 || (a = ri7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || q2a.c(ri7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final krd p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        cw cwVar = this.w0.f;
        if (cwVar != null) {
            cwVar.invalidate();
        }
    }

    @Override
    public final boolean y(vh7 vh7Var) {
        ri7 ri7Var = this.w0;
        if (ri7Var.a == 0 && !ri7Var.g0.d.i && w()) {
            return true;
        }
        return false;
    }
}
