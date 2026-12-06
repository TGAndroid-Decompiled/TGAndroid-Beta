package defpackage;

import org.telegram.tgnet.TLRPC;
public final class aa7 extends utb {
    public final ga7 w0;

    public aa7(ga7 ga7Var) {
        this.w0 = ga7Var;
        this.g0 = ga7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, k97 k97Var) {
        vv1 vv1Var;
        k97 k97Var2;
        ga7 ga7Var = this.w0;
        aa7 aa7Var = ga7Var.e;
        int i3 = aa7Var.v - aa7Var.u;
        ma7 ma7Var = ga7Var.d0;
        if (i3 > qh7.s1(ma7Var.x).n4.Y1.f()) {
            ga7Var.f();
            return;
        }
        o97 o97Var = ma7Var.d;
        o97Var.e = aa7Var.u;
        o97Var.f = aa7Var.v;
        k97 a = ga7Var.a(k97Var);
        if (a != null && ((vv1Var = ma7Var.d.d) == null || vv1Var.m || (k97Var2 = vv1Var.a) == null || k97Var2.f1() != a.f1())) {
            ma7Var.d.d = vv1.b(i, i2, a);
        }
        ma7Var.b();
        ma7Var.a(true);
    }

    @Override
    public final boolean a() {
        k97 a;
        TLRPC.Message message;
        ga7 ga7Var = this.w0;
        if (ga7Var.a == 0 && (a = ga7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        o97 o97Var = ga7Var.d0.d;
        if (o97Var != null && o97Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        k97 a;
        TLRPC.Message message;
        ga7 ga7Var = this.w0;
        int i = ga7Var.a;
        if (i == 0 && !ga7Var.d0.d.i) {
            if (i != 0 || (a = ga7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ks9.c(ga7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final nvb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        xu xuVar = this.w0.f;
        if (xuVar != null) {
            xuVar.invalidate();
        }
    }

    @Override
    public final boolean y(k97 k97Var) {
        ga7 ga7Var = this.w0;
        if (ga7Var.a == 0 && !ga7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
