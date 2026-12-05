package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u97 extends ntb {
    public final aa7 w0;

    public u97(aa7 aa7Var) {
        this.w0 = aa7Var;
        this.g0 = aa7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, e97 e97Var) {
        qv1 qv1Var;
        e97 e97Var2;
        aa7 aa7Var = this.w0;
        u97 u97Var = aa7Var.e;
        int i3 = u97Var.v - u97Var.u;
        ga7 ga7Var = aa7Var.d0;
        if (i3 > kh7.s1(ga7Var.x).n4.Y1.f()) {
            aa7Var.f();
            return;
        }
        i97 i97Var = ga7Var.d;
        i97Var.e = u97Var.u;
        i97Var.f = u97Var.v;
        e97 a = aa7Var.a(e97Var);
        if (a != null && ((qv1Var = ga7Var.d.d) == null || qv1Var.m || (e97Var2 = qv1Var.a) == null || e97Var2.f1() != a.f1())) {
            ga7Var.d.d = qv1.b(i, i2, a);
        }
        ga7Var.b();
        ga7Var.a(true);
    }

    @Override
    public final boolean a() {
        e97 a;
        TLRPC.Message message;
        aa7 aa7Var = this.w0;
        if (aa7Var.a == 0 && (a = aa7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        i97 i97Var = aa7Var.d0.d;
        if (i97Var != null && i97Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        e97 a;
        TLRPC.Message message;
        aa7 aa7Var = this.w0;
        int i = aa7Var.a;
        if (i == 0 && !aa7Var.d0.d.i) {
            if (i != 0 || (a = aa7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || zr9.c(aa7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final hvb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        su suVar = this.w0.f;
        if (suVar != null) {
            suVar.invalidate();
        }
    }

    @Override
    public final boolean y(e97 e97Var) {
        aa7 aa7Var = this.w0;
        if (aa7Var.a == 0 && !aa7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
