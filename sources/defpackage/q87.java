package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q87 extends frb {
    public final w87 w0;

    public q87(w87 w87Var) {
        this.w0 = w87Var;
        this.g0 = w87Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, a87 a87Var) {
        dv1 dv1Var;
        a87 a87Var2;
        w87 w87Var = this.w0;
        q87 q87Var = w87Var.e;
        int i3 = q87Var.v - q87Var.u;
        c97 c97Var = w87Var.d0;
        if (i3 > fg7.s1(c97Var.x).l4.W1.f()) {
            w87Var.f();
            return;
        }
        e87 e87Var = c97Var.d;
        e87Var.e = q87Var.u;
        e87Var.f = q87Var.v;
        a87 a = w87Var.a(a87Var);
        if (a != null && ((dv1Var = c97Var.d.d) == null || dv1Var.m || (a87Var2 = dv1Var.a) == null || a87Var2.e1() != a.e1())) {
            c97Var.d.d = dv1.b(i, i2, a);
        }
        c97Var.b();
        c97Var.a(true);
    }

    @Override
    public final boolean a() {
        a87 a;
        TLRPC.Message message;
        w87 w87Var = this.w0;
        if (w87Var.a == 0 && (a = w87Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        e87 e87Var = w87Var.d0.d;
        if (e87Var != null && e87Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        a87 a;
        TLRPC.Message message;
        w87 w87Var = this.w0;
        int i = w87Var.a;
        if (i == 0 && !w87Var.d0.d.i) {
            if (i != 0 || (a = w87Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || dq9.c(w87Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final ysb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        eu euVar = this.w0.f;
        if (euVar != null) {
            euVar.invalidate();
        }
    }

    @Override
    public final boolean y(a87 a87Var) {
        w87 w87Var = this.w0;
        if (w87Var.a == 0 && !w87Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
