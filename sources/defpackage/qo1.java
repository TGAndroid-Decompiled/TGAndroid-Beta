package defpackage;

import android.view.View;
public final class qo1 implements View.OnLongClickListener {
    public final byte a;
    public final gw1 b;

    public qo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        k97 k97Var;
        k97 k97Var2;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.M9();
            case 1:
                gw1 gw1Var2 = this.b;
                byte b2 = gw1Var2.mc;
                if (b2 == 1 && (k97Var2 = gw1Var2.H5) != null) {
                    gw1Var2.k(k97Var2.f1(), 0, true, 0, true, 0);
                    return true;
                } else if (gw1Var2.x5 == null || b2 != 2 || (k97Var = gw1Var2.F5) == null) {
                    return false;
                } else {
                    gw1Var2.k(k97Var.f1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                k97 k97Var3 = gw1Var.v5;
                if (k97Var3 == null) {
                    return false;
                }
                if (!ul.g(k97Var3.T0)) {
                    return true;
                }
                new h41(s21.a(gw1Var.getParentActivity()), gw1Var.Da).k(false).j();
                return true;
        }
    }
}
