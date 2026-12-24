package defpackage;

import android.content.DialogInterface;
public final class ko1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yx1 b;

    public ko1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                fu1 fu1Var = yx1Var.q2;
                if (fu1Var != null) {
                    fu1Var.c(false);
                    return;
                }
                return;
            case 1:
                yx1Var.K9();
                return;
            case 2:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 3:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 4:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 5:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 6:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 7:
                yx1Var.Pc = null;
                return;
            default:
                yx1Var.E6(false, true, 0.0f);
                return;
        }
    }
}
