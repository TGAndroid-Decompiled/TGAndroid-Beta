package defpackage;

import android.content.DialogInterface;
public final class vm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kw1 b;

    public vm1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                ss1 ss1Var = kw1Var.m2;
                if (ss1Var != null) {
                    ss1Var.c(false);
                    return;
                }
                return;
            case 1:
                kw1Var.D9();
                return;
            case 2:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 3:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 4:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 5:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 6:
                kw1Var.y6(false, true, 0.0f);
                return;
            case 7:
                kw1Var.Ec = null;
                return;
            default:
                kw1Var.y6(false, true, 0.0f);
                return;
        }
    }
}
