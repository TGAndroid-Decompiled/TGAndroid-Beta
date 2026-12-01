package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p87 extends crb {
    public final v87 w0;

    public p87(v87 v87Var) {
        this.w0 = v87Var;
        this.g0 = v87Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, z77 z77Var) {
        dv1 dv1Var;
        z77 z77Var2;
        v87 v87Var = this.w0;
        p87 p87Var = v87Var.e;
        int i3 = p87Var.v - p87Var.u;
        b97 b97Var = v87Var.d0;
        if (i3 > fg7.s1(b97Var.x).l4.W1.f()) {
            v87Var.f();
            return;
        }
        d87 d87Var = b97Var.d;
        d87Var.e = p87Var.u;
        d87Var.f = p87Var.v;
        z77 a = v87Var.a(z77Var);
        if (a != null && ((dv1Var = b97Var.d.d) == null || dv1Var.m || (z77Var2 = dv1Var.a) == null || z77Var2.e1() != a.e1())) {
            b97Var.d.d = dv1.b(i, i2, a);
        }
        b97Var.b();
        b97Var.a(true);
    }

    @Override
    public final boolean a() {
        z77 a;
        TLRPC.Message message;
        v87 v87Var = this.w0;
        if (v87Var.a == 0 && (a = v87Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        d87 d87Var = v87Var.d0.d;
        if (d87Var != null && d87Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        z77 a;
        TLRPC.Message message;
        v87 v87Var = this.w0;
        int i = v87Var.a;
        if (i == 0 && !v87Var.d0.d.i) {
            if (i != 0 || (a = v87Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || aq9.c(v87Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final vsb p() {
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
    public final boolean y(z77 z77Var) {
        v87 v87Var = this.w0;
        if (v87Var.a == 0 && !v87Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
