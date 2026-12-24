package defpackage;

import android.content.DialogInterface;
public final class nm1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zv1 b;

    public nm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                js1 js1Var = zv1Var.n2;
                if (js1Var != null) {
                    js1Var.c(false);
                    return;
                }
                return;
            case 1:
                zv1Var.C9();
                return;
            case 2:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 3:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 4:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 5:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 6:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 7:
                zv1Var.Kc = null;
                return;
            default:
                zv1Var.x6(false, true, 0.0f);
                return;
        }
    }
}
