package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gi7 extends g5c {
    public final mi7 w0;

    public gi7(mi7 mi7Var) {
        this.w0 = mi7Var;
        this.g0 = mi7Var.g0.J;
    }

    @Override
    public final void H(int i, int i2, qh7 qh7Var) {
        lx1 lx1Var;
        qh7 qh7Var2;
        mi7 mi7Var = this.w0;
        gi7 gi7Var = mi7Var.e;
        int i3 = gi7Var.v - gi7Var.u;
        si7 si7Var = mi7Var.g0;
        if (i3 > cq7.w1(si7Var.x).r4.c2.f()) {
            mi7Var.f();
            return;
        }
        uh7 uh7Var = si7Var.d;
        uh7Var.e = gi7Var.u;
        uh7Var.f = gi7Var.v;
        qh7 a = mi7Var.a(qh7Var);
        if (a != null && ((lx1Var = si7Var.d.d) == null || lx1Var.m || (qh7Var2 = lx1Var.a) == null || qh7Var2.i1() != a.i1())) {
            si7Var.d.d = lx1.b(i, i2, a);
        }
        si7Var.b();
        si7Var.a(true);
    }

    @Override
    public final boolean a() {
        qh7 a;
        TLRPC.Message message;
        mi7 mi7Var = this.w0;
        if (mi7Var.a == 0 && (a = mi7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        uh7 uh7Var = mi7Var.g0.d;
        if (uh7Var != null && uh7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        qh7 a;
        TLRPC.Message message;
        mi7 mi7Var = this.w0;
        int i = mi7Var.a;
        if (i == 0 && !mi7Var.g0.d.i) {
            if (i != 0 || (a = mi7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || w1a.c(mi7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final z6c p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        ew ewVar = this.w0.f;
        if (ewVar != null) {
            ewVar.invalidate();
        }
    }

    @Override
    public final boolean y(qh7 qh7Var) {
        mi7 mi7Var = this.w0;
        if (mi7Var.a == 0 && !mi7Var.g0.d.i && w()) {
            return true;
        }
        return false;
    }
}
