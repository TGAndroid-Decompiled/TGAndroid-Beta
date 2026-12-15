package defpackage;

import android.content.DialogInterface;
public final class rm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final gw1 b;

    public rm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                qs1 qs1Var = gw1Var.m2;
                if (qs1Var != null) {
                    qs1Var.c(false);
                    return;
                }
                return;
            case 1:
                gw1Var.A9();
                return;
            case 2:
                gw1Var.x6(false, true, 0.0f);
                return;
            case 3:
                gw1Var.x6(false, true, 0.0f);
                return;
            case 4:
                gw1Var.x6(false, true, 0.0f);
                return;
            case 5:
                gw1Var.x6(false, true, 0.0f);
                return;
            case 6:
                gw1Var.x6(false, true, 0.0f);
                return;
            case 7:
                gw1Var.Hc = null;
                return;
            default:
                gw1Var.x6(false, true, 0.0f);
                return;
        }
    }
}
