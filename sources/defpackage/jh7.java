package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jh7 extends l4c {
    public final ph7 w0;

    public jh7(ph7 ph7Var) {
        this.w0 = ph7Var;
        this.g0 = ph7Var.g0.J;
    }

    @Override
    public final void H(int i, int i2, ug7 ug7Var) {
        ow1 ow1Var;
        ug7 ug7Var2;
        ph7 ph7Var = this.w0;
        jh7 jh7Var = ph7Var.e;
        int i3 = jh7Var.v - jh7Var.u;
        vh7 vh7Var = ph7Var.g0;
        if (i3 > ep7.s1(vh7Var.x).q4.X1.f()) {
            ph7Var.f();
            return;
        }
        yg7 yg7Var = vh7Var.d;
        yg7Var.e = jh7Var.u;
        yg7Var.f = jh7Var.v;
        ug7 a = ph7Var.a(ug7Var);
        if (a != null && ((ow1Var = vh7Var.d.d) == null || ow1Var.m || (ug7Var2 = ow1Var.a) == null || ug7Var2.f1() != a.f1())) {
            vh7Var.d.d = ow1.b(i, i2, a);
        }
        vh7Var.b();
        vh7Var.a(true);
    }

    @Override
    public final boolean a() {
        ug7 a;
        TLRPC.Message message;
        ph7 ph7Var = this.w0;
        if (ph7Var.a == 0 && (a = ph7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        yg7 yg7Var = ph7Var.g0.d;
        if (yg7Var != null && yg7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        ug7 a;
        TLRPC.Message message;
        ph7 ph7Var = this.w0;
        int i = ph7Var.a;
        if (i == 0 && !ph7Var.g0.d.i) {
            if (i != 0 || (a = ph7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || h1a.c(ph7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final f6c p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        ev evVar = this.w0.f;
        if (evVar != null) {
            evVar.invalidate();
        }
    }

    @Override
    public final boolean y(ug7 ug7Var) {
        ph7 ph7Var = this.w0;
        if (ph7Var.a == 0 && !ph7Var.g0.d.i && w()) {
            return true;
        }
        return false;
    }
}
