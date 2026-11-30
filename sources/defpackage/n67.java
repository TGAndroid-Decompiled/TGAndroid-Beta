package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n67 extends rob {
    public final t67 w0;

    public n67(t67 t67Var) {
        this.w0 = t67Var;
        this.g0 = t67Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, y57 y57Var) {
        ru1 ru1Var;
        y57 y57Var2;
        t67 t67Var = this.w0;
        n67 n67Var = t67Var.e;
        int i3 = n67Var.v - n67Var.u;
        z67 z67Var = t67Var.d0;
        if (i3 > ce7.s1(z67Var.x).l4.V1.f()) {
            t67Var.f();
            return;
        }
        c67 c67Var = z67Var.d;
        c67Var.e = n67Var.u;
        c67Var.f = n67Var.v;
        y57 a = t67Var.a(y57Var);
        if (a != null && ((ru1Var = z67Var.d.d) == null || ru1Var.m || (y57Var2 = ru1Var.a) == null || y57Var2.e1() != a.e1())) {
            z67Var.d.d = ru1.b(i, i2, a);
        }
        z67Var.b();
        z67Var.a(true);
    }

    @Override
    public final boolean a() {
        y57 a;
        TLRPC.Message message;
        t67 t67Var = this.w0;
        if (t67Var.a == 0 && (a = t67Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        c67 c67Var = t67Var.d0.d;
        if (c67Var != null && c67Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        y57 a;
        TLRPC.Message message;
        t67 t67Var = this.w0;
        int i = t67Var.a;
        if (i == 0 && !t67Var.d0.d.i) {
            if (i != 0 || (a = t67Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || tn9.c(t67Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final kqb p() {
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
    public final boolean y(y57 y57Var) {
        t67 t67Var = this.w0;
        if (t67Var.a == 0 && !t67Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
