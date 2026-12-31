package defpackage;

import android.view.View;
public final class fo1 implements View.OnLongClickListener {
    public final byte a;
    public final wu1 b;

    public fo1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        z77 z77Var;
        z77 z77Var2;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                return wu1Var.X9();
            case 1:
                wu1 wu1Var2 = this.b;
                byte b2 = wu1Var2.wc;
                if (b2 == 1 && (z77Var2 = wu1Var2.M5) != null) {
                    wu1Var2.k(z77Var2.j1(), 0, true, 0, true, 0);
                    return true;
                } else if (wu1Var2.C5 == null || b2 != 2 || (z77Var = wu1Var2.K5) == null) {
                    return false;
                } else {
                    wu1Var2.k(z77Var.j1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                z77 z77Var3 = wu1Var.A5;
                if (z77Var3 == null) {
                    return false;
                }
                if (!pm.g(z77Var3.T0)) {
                    return true;
                }
                new j41(w21.a(wu1Var.getParentActivity()), wu1Var.Na).k(false).j();
                return true;
        }
    }
}
