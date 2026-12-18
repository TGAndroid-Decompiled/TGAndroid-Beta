package defpackage;

import android.view.View;
public final class mp1 implements View.OnLongClickListener {
    public final byte a;
    public final zw1 b;

    public mp1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        ug7 ug7Var;
        ug7 ug7Var2;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                return zw1Var.Q9();
            case 1:
                zw1 zw1Var2 = this.b;
                byte b2 = zw1Var2.tc;
                if (b2 == 1 && (ug7Var2 = zw1Var2.K5) != null) {
                    zw1Var2.l(ug7Var2.f1(), 0, true, 0, true, 0);
                    return true;
                } else if (zw1Var2.A5 == null || b2 != 2 || (ug7Var = zw1Var2.I5) == null) {
                    return false;
                } else {
                    zw1Var2.l(ug7Var.f1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                ug7 ug7Var3 = zw1Var.y5;
                if (ug7Var3 == null) {
                    return false;
                }
                if (!cm.g(ug7Var3.T0)) {
                    return true;
                }
                new d51(p31.a(zw1Var.getParentActivity()), zw1Var.Ka).k(false).j();
                return true;
        }
    }
}
