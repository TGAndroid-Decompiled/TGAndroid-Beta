package defpackage;

import android.content.DialogInterface;
public final class io1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wx1 b;

    public io1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                du1 du1Var = wx1Var.q2;
                if (du1Var != null) {
                    du1Var.c(false);
                    return;
                }
                return;
            case 1:
                wx1Var.L9();
                return;
            case 2:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 3:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 4:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 5:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 6:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 7:
                wx1Var.Pc = null;
                return;
            default:
                wx1Var.E6(false, true, 0.0f);
                return;
        }
    }
}
