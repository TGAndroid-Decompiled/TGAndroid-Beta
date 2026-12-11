package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sa7 extends mub {
    public final ya7 w0;

    public sa7(ya7 ya7Var) {
        this.w0 = ya7Var;
        this.g0 = ya7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, ca7 ca7Var) {
        wv1 wv1Var;
        ca7 ca7Var2;
        ya7 ya7Var = this.w0;
        sa7 sa7Var = ya7Var.e;
        int i3 = sa7Var.v - sa7Var.u;
        eb7 eb7Var = ya7Var.d0;
        if (i3 > li7.s1(eb7Var.x).n4.X1.f()) {
            ya7Var.f();
            return;
        }
        ga7 ga7Var = eb7Var.d;
        ga7Var.e = sa7Var.u;
        ga7Var.f = sa7Var.v;
        ca7 a = ya7Var.a(ca7Var);
        if (a != null && ((wv1Var = eb7Var.d.d) == null || wv1Var.m || (ca7Var2 = wv1Var.a) == null || ca7Var2.f1() != a.f1())) {
            eb7Var.d.d = wv1.b(i, i2, a);
        }
        eb7Var.b();
        eb7Var.a(true);
    }

    @Override
    public final boolean a() {
        ca7 a;
        TLRPC.Message message;
        ya7 ya7Var = this.w0;
        if (ya7Var.a == 0 && (a = ya7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        ga7 ga7Var = ya7Var.d0.d;
        if (ga7Var != null && ga7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        ca7 a;
        TLRPC.Message message;
        ya7 ya7Var = this.w0;
        int i = ya7Var.a;
        if (i == 0 && !ya7Var.d0.d.i) {
            if (i != 0 || (a = ya7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ys9.c(ya7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final ewb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        bv bvVar = this.w0.f;
        if (bvVar != null) {
            bvVar.invalidate();
        }
    }

    @Override
    public final boolean y(ca7 ca7Var) {
        ya7 ya7Var = this.w0;
        if (ya7Var.a == 0 && !ya7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
