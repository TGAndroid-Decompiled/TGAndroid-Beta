package defpackage;

import android.content.DialogInterface;
public final class in3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final gq3 b;

    public in3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.f4();
                return;
            case 1:
                if (gq3Var.b4 != null) {
                    gq3Var.getMessagesController().A4(0L, gq3Var.b4);
                    gq3Var.b4 = null;
                    gq3Var.o5();
                    return;
                }
                return;
            case 2:
                gq3Var.H3(true);
                return;
            default:
                gq3Var.H3(true);
                return;
        }
    }
}
