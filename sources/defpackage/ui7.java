package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ui7 extends n6c {
    public final aj7 w0;

    public ui7(aj7 aj7Var) {
        this.w0 = aj7Var;
        this.g0 = aj7Var.g0.J;
    }

    @Override
    public final void H(int i, int i2, fi7 fi7Var) {
        nx1 nx1Var;
        fi7 fi7Var2;
        aj7 aj7Var = this.w0;
        ui7 ui7Var = aj7Var.e;
        int i3 = ui7Var.v - ui7Var.u;
        gj7 gj7Var = aj7Var.g0;
        if (i3 > pq7.v1(gj7Var.x).r4.c2.f()) {
            aj7Var.f();
            return;
        }
        ji7 ji7Var = gj7Var.d;
        ji7Var.e = ui7Var.u;
        ji7Var.f = ui7Var.v;
        fi7 a = aj7Var.a(fi7Var);
        if (a != null && ((nx1Var = gj7Var.d.d) == null || nx1Var.m || (fi7Var2 = nx1Var.a) == null || fi7Var2.i1() != a.i1())) {
            gj7Var.d.d = nx1.b(i, i2, a);
        }
        gj7Var.b();
        gj7Var.a(true);
    }

    @Override
    public final boolean a() {
        fi7 a;
        TLRPC.Message message;
        aj7 aj7Var = this.w0;
        if (aj7Var.a == 0 && (a = aj7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        ji7 ji7Var = aj7Var.g0.d;
        if (ji7Var != null && ji7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        fi7 a;
        TLRPC.Message message;
        aj7 aj7Var = this.w0;
        int i = aj7Var.a;
        if (i == 0 && !aj7Var.g0.d.i) {
            if (i != 0 || (a = aj7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || x2a.c(aj7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final h8c p() {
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
    public final boolean y(fi7 fi7Var) {
        aj7 aj7Var = this.w0;
        if (aj7Var.a == 0 && !aj7Var.g0.d.i && w()) {
            return true;
        }
        return false;
    }
}
