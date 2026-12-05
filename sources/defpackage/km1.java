package defpackage;

import android.content.DialogInterface;
public final class km1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bw1 b;

    public km1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                hs1 hs1Var = bw1Var.m2;
                if (hs1Var != null) {
                    hs1Var.c(false);
                    return;
                }
                return;
            case 1:
                bw1Var.D9();
                return;
            case 2:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 3:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 4:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 5:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 6:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 7:
                bw1Var.Ec = null;
                return;
            default:
                bw1Var.y6(false, true, 0.0f);
                return;
        }
    }
}
