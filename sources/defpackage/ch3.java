package defpackage;

import android.content.DialogInterface;
public final class ch3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final dk3 b;

    public ch3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.W3();
                return;
            case 1:
                if (dk3Var.Y3 != null) {
                    dk3Var.getMessagesController().v4(0L, dk3Var.Y3);
                    dk3Var.Y3 = null;
                    dk3Var.f5();
                    return;
                }
                return;
            case 2:
                dk3Var.z3(true);
                return;
            default:
                dk3Var.z3(true);
                return;
        }
    }
}
