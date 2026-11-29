package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h77 extends dpb {
    public final n77 w0;

    public h77(n77 n77Var) {
        this.w0 = n77Var;
        this.g0 = n77Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, s67 s67Var) {
        ov1 ov1Var;
        s67 s67Var2;
        n77 n77Var = this.w0;
        h77 h77Var = n77Var.e;
        int i3 = h77Var.v - h77Var.u;
        t77 t77Var = n77Var.d0;
        if (i3 > ye7.t1(t77Var.x).m4.V1.f()) {
            n77Var.f();
            return;
        }
        w67 w67Var = t77Var.d;
        w67Var.e = h77Var.u;
        w67Var.f = h77Var.v;
        s67 a = n77Var.a(s67Var);
        if (a != null && ((ov1Var = t77Var.d.d) == null || ov1Var.m || (s67Var2 = ov1Var.a) == null || s67Var2.e1() != a.e1())) {
            t77Var.d.d = ov1.b(i, i2, a);
        }
        t77Var.b();
        t77Var.a(true);
    }

    @Override
    public final boolean a() {
        s67 a;
        TLRPC.Message message;
        n77 n77Var = this.w0;
        if (n77Var.a == 0 && (a = n77Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        w67 w67Var = n77Var.d0.d;
        if (w67Var != null && w67Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        s67 a;
        TLRPC.Message message;
        n77 n77Var = this.w0;
        int i = n77Var.a;
        if (i == 0 && !n77Var.d0.d.i) {
            if (i != 0 || (a = n77Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || do9.c(n77Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final wqb p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        fv fvVar = this.w0.f;
        if (fvVar != null) {
            fvVar.invalidate();
        }
    }

    @Override
    public final boolean y(s67 s67Var) {
        n77 n77Var = this.w0;
        if (n77Var.a == 0 && !n77Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
