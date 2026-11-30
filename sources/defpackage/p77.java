package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p77 extends zpb {
    public final v77 w0;

    public p77(v77 v77Var) {
        this.w0 = v77Var;
        this.g0 = v77Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, a77 a77Var) {
        ru1 ru1Var;
        a77 a77Var2;
        v77 v77Var = this.w0;
        p77 p77Var = v77Var.e;
        int i3 = p77Var.v - p77Var.u;
        b87 b87Var = v77Var.d0;
        if (i3 > ef7.s1(b87Var.x).l4.W1.f()) {
            v77Var.f();
            return;
        }
        e77 e77Var = b87Var.d;
        e77Var.e = p77Var.u;
        e77Var.f = p77Var.v;
        a77 a = v77Var.a(a77Var);
        if (a != null && ((ru1Var = b87Var.d.d) == null || ru1Var.m || (a77Var2 = ru1Var.a) == null || a77Var2.e1() != a.e1())) {
            b87Var.d.d = ru1.b(i, i2, a);
        }
        b87Var.b();
        b87Var.a(true);
    }

    @Override
    public final boolean a() {
        a77 a;
        TLRPC.Message message;
        v77 v77Var = this.w0;
        if (v77Var.a == 0 && (a = v77Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        e77 e77Var = v77Var.d0.d;
        if (e77Var != null && e77Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        a77 a;
        TLRPC.Message message;
        v77 v77Var = this.w0;
        int i = v77Var.a;
        if (i == 0 && !v77Var.d0.d.i) {
            if (i != 0 || (a = v77Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ap9.c(v77Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final trb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        fu fuVar = this.w0.f;
        if (fuVar != null) {
            fuVar.invalidate();
        }
    }

    @Override
    public final boolean y(a77 a77Var) {
        v77 v77Var = this.w0;
        if (v77Var.a == 0 && !v77Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
