package defpackage;

import android.content.DialogInterface;
public final class mn1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zw1 b;

    public mn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                it1 it1Var = zw1Var.p2;
                if (it1Var != null) {
                    it1Var.c(false);
                    return;
                }
                return;
            case 1:
                zw1Var.H9();
                return;
            case 2:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 3:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 4:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 5:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 6:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 7:
                zw1Var.Lc = null;
                return;
            default:
                zw1Var.E6(false, true, 0.0f);
                return;
        }
    }
}
