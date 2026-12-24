package defpackage;

import android.view.View;
public final class po1 implements View.OnLongClickListener {
    public final byte a;
    public final zv1 b;

    public po1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        fc7 fc7Var;
        fc7 fc7Var2;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                return zv1Var.L9();
            case 1:
                zv1 zv1Var2 = this.b;
                byte b2 = zv1Var2.sc;
                if (b2 == 1 && (fc7Var2 = zv1Var2.I5) != null) {
                    zv1Var2.k(fc7Var2.i1(), 0, true, 0, true, 0);
                    return true;
                } else if (zv1Var2.y5 == null || b2 != 2 || (fc7Var = zv1Var2.G5) == null) {
                    return false;
                } else {
                    zv1Var2.k(fc7Var.i1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                fc7 fc7Var3 = zv1Var.w5;
                if (fc7Var3 == null) {
                    return false;
                }
                if (!bm.g(fc7Var3.T0)) {
                    return true;
                }
                new j41(u21.a(zv1Var.getParentActivity()), zv1Var.Ia).k(false).j();
                return true;
        }
    }
}
