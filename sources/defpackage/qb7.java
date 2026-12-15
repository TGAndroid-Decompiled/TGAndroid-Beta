package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qb7 extends gwb {
    public final wb7 w0;

    public qb7(wb7 wb7Var) {
        this.w0 = wb7Var;
        this.g0 = wb7Var.d0.G;
    }

    @Override
    public final void H(int i, int i2, ab7 ab7Var) {
        vv1 vv1Var;
        ab7 ab7Var2;
        wb7 wb7Var = this.w0;
        qb7 qb7Var = wb7Var.e;
        int i3 = qb7Var.v - qb7Var.u;
        cc7 cc7Var = wb7Var.d0;
        if (i3 > lj7.s1(cc7Var.x).n4.W1.f()) {
            wb7Var.f();
            return;
        }
        eb7 eb7Var = cc7Var.d;
        eb7Var.e = qb7Var.u;
        eb7Var.f = qb7Var.v;
        ab7 a = wb7Var.a(ab7Var);
        if (a != null && ((vv1Var = cc7Var.d.d) == null || vv1Var.m || (ab7Var2 = vv1Var.a) == null || ab7Var2.f1() != a.f1())) {
            cc7Var.d.d = vv1.b(i, i2, a);
        }
        cc7Var.b();
        cc7Var.a(true);
    }

    @Override
    public final boolean a() {
        ab7 a;
        TLRPC.Message message;
        wb7 wb7Var = this.w0;
        if (wb7Var.a == 0 && (a = wb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        eb7 eb7Var = wb7Var.d0.d;
        if (eb7Var != null && eb7Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        ab7 a;
        TLRPC.Message message;
        wb7 wb7Var = this.w0;
        int i = wb7Var.a;
        if (i == 0 && !wb7Var.d0.d.i) {
            if (i != 0 || (a = wb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || gu9.c(wb7Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final yxb p() {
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
    public final boolean y(ab7 ab7Var) {
        wb7 wb7Var = this.w0;
        if (wb7Var.a == 0 && !wb7Var.d0.d.i && w()) {
            return true;
        }
        return false;
    }
}
