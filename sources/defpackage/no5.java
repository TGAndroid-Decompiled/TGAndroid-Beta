package defpackage;

import android.view.View;
public final class no5 implements nz4, we, a78 {
    public final byte a;
    public final ap5 b;

    public no5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override
    public final void c(int i) {
        ap5 ap5Var = this.b;
        ap5Var.b.a(Math.min(i, ap5Var.g0));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 1:
                ap5Var.A0();
                return;
            default:
                ap5Var.finishFragment();
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        int i = cn.J0(ipdVar, false).d;
        ap5 ap5Var = this.b;
        ap5Var.q0 = i;
        db1 db1Var = ap5Var.J;
        if (db1Var != null) {
            db1Var.setPadding(0, 0, 0, i);
        }
        ap5Var.s0();
        ap5Var.q0();
        return ipd.b;
    }
}
