package defpackage;

import android.content.DialogInterface;
public final class eo1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rx1 b;

    public eo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                yt1 yt1Var = rx1Var.q2;
                if (yt1Var != null) {
                    yt1Var.c(false);
                    return;
                }
                return;
            case 1:
                rx1Var.O9();
                return;
            case 2:
                rx1Var.F6(false, true, 0.0f);
                return;
            case 3:
                rx1Var.F6(false, true, 0.0f);
                return;
            case 4:
                rx1Var.F6(false, true, 0.0f);
                return;
            case 5:
                rx1Var.F6(false, true, 0.0f);
                return;
            case 6:
                rx1Var.F6(false, true, 0.0f);
                return;
            case 7:
                rx1Var.Qc = null;
                return;
            default:
                rx1Var.F6(false, true, 0.0f);
                return;
        }
    }
}
