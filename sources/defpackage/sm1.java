package defpackage;

import android.content.DialogInterface;
public final class sm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final hw1 b;

    public sm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                qs1 qs1Var = hw1Var.m2;
                if (qs1Var != null) {
                    qs1Var.c(false);
                    return;
                }
                return;
            case 1:
                hw1Var.E9();
                return;
            case 2:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 3:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 4:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 5:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 6:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 7:
                hw1Var.Ic = null;
                return;
            default:
                hw1Var.z6(false, true, 0.0f);
                return;
        }
    }
}
