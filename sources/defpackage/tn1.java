package defpackage;

import android.view.View;
public final class tn1 implements View.OnLongClickListener {
    public final byte a;
    public final cv1 b;

    public tn1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        a77 a77Var;
        a77 a77Var2;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                return cv1Var.L9();
            case 1:
                cv1 cv1Var2 = this.b;
                byte b2 = cv1Var2.hc;
                if (b2 == 1 && (a77Var2 = cv1Var2.H5) != null) {
                    cv1Var2.I(a77Var2.e1(), 0, 0, 0, true, true);
                    return true;
                } else if (cv1Var2.x5 == null || b2 != 2 || (a77Var = cv1Var2.F5) == null) {
                    return false;
                } else {
                    cv1Var2.I(a77Var.e1(), 0, 0, 0, true, true);
                    return true;
                }
            default:
                a77 a77Var3 = cv1Var.v5;
                if (a77Var3 == null) {
                    return false;
                }
                if (!hl.g(a77Var3.T0)) {
                    return true;
                }
                new e31(p11.a(cv1Var.getParentActivity()), cv1Var.Da).k(false).j();
                return true;
        }
    }
}
