package defpackage;

import android.view.View;
public final class ro1 implements View.OnLongClickListener {
    public final byte a;
    public final gw1 b;

    public ro1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        xa7 xa7Var;
        xa7 xa7Var2;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.J9();
            case 1:
                gw1 gw1Var2 = this.b;
                byte b2 = gw1Var2.pc;
                if (b2 == 1 && (xa7Var2 = gw1Var2.H5) != null) {
                    gw1Var2.k(xa7Var2.f1(), 0, true, 0, true, 0);
                    return true;
                } else if (gw1Var2.x5 == null || b2 != 2 || (xa7Var = gw1Var2.F5) == null) {
                    return false;
                } else {
                    gw1Var2.k(xa7Var.f1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                xa7 xa7Var3 = gw1Var.v5;
                if (xa7Var3 == null) {
                    return false;
                }
                if (!bm.g(xa7Var3.T0)) {
                    return true;
                }
                new m41(x21.a(gw1Var.getParentActivity()), gw1Var.Ga).k(false).j();
                return true;
        }
    }
}
