package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i97 extends zrb {
    public final o97 w0;

    public i97(o97 o97Var) {
        this.w0 = o97Var;
        this.g0 = o97Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, s87 s87Var) {
        qv1 qv1Var;
        s87 s87Var2;
        o97 o97Var = this.w0;
        i97 i97Var = o97Var.e;
        int i3 = i97Var.v - i97Var.u;
        u97 u97Var = o97Var.d0;
        if (i3 > yg7.s1(u97Var.x).l4.X1.f()) {
            o97Var.f();
            return;
        }
        w87 w87Var = u97Var.d;
        w87Var.e = i97Var.u;
        w87Var.f = i97Var.v;
        s87 a = o97Var.a(s87Var);
        if (a != null && ((qv1Var = u97Var.d.d) == null || qv1Var.m || (s87Var2 = qv1Var.a) == null || s87Var2.e1() != a.e1())) {
            u97Var.d.d = qv1.b(i, i2, a);
        }
        u97Var.b();
        u97Var.a(true);
    }

    @Override
    public final boolean a() {
        s87 a;
        TLRPC.Message message;
        o97 o97Var = this.w0;
        if (o97Var.a == 0 && (a = o97Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        w87 w87Var = o97Var.d0.d;
        if (w87Var != null && w87Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        s87 a;
        TLRPC.Message message;
        o97 o97Var = this.w0;
        int i = o97Var.a;
        if (i == 0 && !o97Var.d0.d.i) {
            if (i != 0 || (a = o97Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || uq9.c(o97Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final rtb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        ru ruVar = this.w0.f;
        if (ruVar != null) {
            ruVar.invalidate();
        }
    }

    @Override
    public final boolean y(s87 s87Var) {
        o97 o97Var = this.w0;
        if (o97Var.a == 0 && !o97Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
