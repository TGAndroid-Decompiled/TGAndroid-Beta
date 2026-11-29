package defpackage;

import android.content.DialogInterface;
public final class km1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zv1 b;

    public km1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                hs1 hs1Var = zv1Var.m2;
                if (hs1Var != null) {
                    hs1Var.c(false);
                    return;
                }
                return;
            case 1:
                zv1Var.E9();
                return;
            case 2:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 3:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 4:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 5:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 6:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 7:
                zv1Var.yc = null;
                return;
            default:
                zv1Var.y6(false, true, 0.0f);
                return;
        }
    }
}
