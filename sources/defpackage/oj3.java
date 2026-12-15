package defpackage;

import android.content.DialogInterface;
public final class oj3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nm3 b;

    public oj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.Y3();
                return;
            case 1:
                if (nm3Var.Y3 != null) {
                    nm3Var.getMessagesController().w4(0L, nm3Var.Y3);
                    nm3Var.Y3 = null;
                    nm3Var.h5();
                    return;
                }
                return;
            case 2:
                nm3Var.A3(true);
                return;
            default:
                nm3Var.A3(true);
                return;
        }
    }
}
