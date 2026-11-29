package defpackage;

import android.view.View;
public final class ro1 implements View.OnLongClickListener {
    public final byte a;
    public final zv1 b;

    public ro1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        s67 s67Var;
        s67 s67Var2;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                return zv1Var.N9();
            case 1:
                zv1 zv1Var2 = this.b;
                byte b2 = zv1Var2.ec;
                if (b2 == 1 && (s67Var2 = zv1Var2.H5) != null) {
                    zv1Var2.J(s67Var2.e1(), 0, 0, 0, true, true);
                    return true;
                } else if (zv1Var2.x5 == null || b2 != 2 || (s67Var = zv1Var2.F5) == null) {
                    return false;
                } else {
                    zv1Var2.J(s67Var.e1(), 0, 0, 0, true, true);
                    return true;
                }
            default:
                s67 s67Var3 = zv1Var.v5;
                if (s67Var3 == null) {
                    return false;
                }
                if (!hm.g(s67Var3.T0)) {
                    return true;
                }
                new d41(o21.a(zv1Var.getParentActivity()), zv1Var.Ca).k(false).j();
                return true;
        }
    }
}
