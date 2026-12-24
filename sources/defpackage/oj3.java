package defpackage;

import android.content.DialogInterface;
public final class oj3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final om3 b;

    public oj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Y3();
                return;
            case 1:
                if (om3Var.Y3 != null) {
                    om3Var.getMessagesController().y4(0L, om3Var.Y3);
                    om3Var.Y3 = null;
                    om3Var.h5();
                    return;
                }
                return;
            case 2:
                om3Var.A3(true);
                return;
            default:
                om3Var.A3(true);
                return;
        }
    }
}
