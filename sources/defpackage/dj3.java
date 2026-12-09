package defpackage;

import android.content.DialogInterface;
public final class dj3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bm3 b;

    public dj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.X3();
                return;
            case 1:
                if (bm3Var.Y3 != null) {
                    bm3Var.getMessagesController().w4(0L, bm3Var.Y3);
                    bm3Var.Y3 = null;
                    bm3Var.g5();
                    return;
                }
                return;
            case 2:
                bm3Var.z3(true);
                return;
            default:
                bm3Var.z3(true);
                return;
        }
    }
}
