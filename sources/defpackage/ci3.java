package defpackage;

import android.content.DialogInterface;
public final class ci3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bl3 b;

    public ci3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.X3();
                return;
            case 1:
                if (bl3Var.Y3 != null) {
                    bl3Var.getMessagesController().w4(0L, bl3Var.Y3);
                    bl3Var.Y3 = null;
                    bl3Var.g5();
                    return;
                }
                return;
            case 2:
                bl3Var.A3(true);
                return;
            default:
                bl3Var.A3(true);
                return;
        }
    }
}
