package defpackage;

import android.content.DialogInterface;
public final class nm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final cw1 b;

    public nm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                is1 is1Var = cw1Var.m2;
                if (is1Var != null) {
                    is1Var.c(false);
                    return;
                }
                return;
            case 1:
                cw1Var.D9();
                return;
            case 2:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 3:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 4:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 5:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 6:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 7:
                cw1Var.zc = null;
                return;
            default:
                cw1Var.y6(false, true, 0.0f);
                return;
        }
    }
}
