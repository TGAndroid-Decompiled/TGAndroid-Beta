package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vc7 extends ryb {
    public final bd7 w0;

    public vc7(bd7 bd7Var) {
        this.w0 = bd7Var;
        this.g0 = bd7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, fc7 fc7Var) {
        ov1 ov1Var;
        fc7 fc7Var2;
        bd7 bd7Var = this.w0;
        vc7 vc7Var = bd7Var.e;
        int i3 = vc7Var.v - vc7Var.u;
        hd7 hd7Var = bd7Var.d0;
        if (i3 > pk7.u1(hd7Var.x).n4.c2.f()) {
            bd7Var.f();
            return;
        }
        jc7 jc7Var = hd7Var.d;
        jc7Var.e = vc7Var.u;
        jc7Var.f = vc7Var.v;
        fc7 a = bd7Var.a(fc7Var);
        if (a != null && ((ov1Var = hd7Var.d.d) == null || ov1Var.m || (fc7Var2 = ov1Var.a) == null || fc7Var2.i1() != a.i1())) {
            hd7Var.d.d = ov1.b(i, i2, a);
        }
        hd7Var.b();
        hd7Var.a(true);
    }

    @Override
    public final boolean a() {
        fc7 a;
        TLRPC.Message message;
        bd7 bd7Var = this.w0;
        if (bd7Var.a == 0 && (a = bd7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        jc7 jc7Var = bd7Var.d0.d;
        if (jc7Var != null && jc7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        fc7 a;
        TLRPC.Message message;
        bd7 bd7Var = this.w0;
        int i = bd7Var.a;
        if (i == 0 && !bd7Var.d0.d.i) {
            if (i != 0 || (a = bd7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ew9.c(bd7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final k0c p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        cv cvVar = this.w0.f;
        if (cvVar != null) {
            cvVar.invalidate();
        }
    }

    @Override
    public final boolean y(fc7 fc7Var) {
        bd7 bd7Var = this.w0;
        if (bd7Var.a == 0 && !bd7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
