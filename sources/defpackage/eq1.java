package defpackage;

import android.view.View;
public final class eq1 implements View.OnLongClickListener {
    public final byte a;
    public final rx1 b;

    public eq1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        vh7 vh7Var;
        vh7 vh7Var2;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                return rx1Var.X9();
            case 1:
                rx1 rx1Var2 = this.b;
                byte b2 = rx1Var2.wc;
                if (b2 == 1 && (vh7Var2 = rx1Var2.M5) != null) {
                    rx1Var2.l(vh7Var2.i1(), 0, true, 0, true, 0);
                    return true;
                } else if (rx1Var2.C5 == null || b2 != 2 || (vh7Var = rx1Var2.K5) == null) {
                    return false;
                } else {
                    rx1Var2.l(vh7Var.i1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                vh7 vh7Var3 = rx1Var.A5;
                if (vh7Var3 == null) {
                    return false;
                }
                if (!an.g(vh7Var3.T0)) {
                    return true;
                }
                new x51(j41.a(rx1Var.getParentActivity()), rx1Var.Na).k(false).j();
                return true;
        }
    }
}
