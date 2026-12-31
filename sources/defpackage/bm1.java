package defpackage;

import android.content.DialogInterface;
public final class bm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wu1 b;

    public bm1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                sr1 sr1Var = wu1Var.q2;
                if (sr1Var != null) {
                    sr1Var.c(false);
                    return;
                }
                return;
            case 1:
                wu1Var.O9();
                return;
            case 2:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 3:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 4:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 5:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 6:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 7:
                wu1Var.Qc = null;
                return;
            default:
                wu1Var.F6(false, true, 0.0f);
                return;
        }
    }
}
