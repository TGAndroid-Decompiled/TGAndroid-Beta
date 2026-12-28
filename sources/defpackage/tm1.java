package defpackage;

import android.content.DialogInterface;
public final class tm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yv1 b;

    public tm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = yv1Var.q2;
                if (ls1Var != null) {
                    ls1Var.c(false);
                    return;
                }
                return;
            case 1:
                yv1Var.O9();
                return;
            case 2:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 3:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 4:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 5:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 6:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 7:
                yv1Var.Qc = null;
                return;
            default:
                yv1Var.F6(false, true, 0.0f);
                return;
        }
    }
}
