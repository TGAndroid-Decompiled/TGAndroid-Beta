package defpackage;

import android.content.DialogInterface;
public final class cj3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final am3 b;

    public cj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3();
                return;
            case 1:
                if (am3Var.Y3 != null) {
                    am3Var.getMessagesController().w4(0L, am3Var.Y3);
                    am3Var.Y3 = null;
                    am3Var.h5();
                    return;
                }
                return;
            case 2:
                am3Var.A3(true);
                return;
            default:
                am3Var.A3(true);
                return;
        }
    }
}
