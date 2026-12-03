package defpackage;

import android.content.DialogInterface;
public final class si3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final sl3 b;

    public si3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.X3();
                return;
            case 1:
                if (sl3Var.Y3 != null) {
                    sl3Var.getMessagesController().w4(0L, sl3Var.Y3);
                    sl3Var.Y3 = null;
                    sl3Var.g5();
                    return;
                }
                return;
            case 2:
                sl3Var.A3(true);
                return;
            default:
                sl3Var.A3(true);
                return;
        }
    }
}
