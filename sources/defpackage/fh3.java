package defpackage;

import android.content.DialogInterface;
public final class fh3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final gk3 b;

    public fh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.W3();
                return;
            case 1:
                if (gk3Var.Y3 != null) {
                    gk3Var.getMessagesController().v4(0L, gk3Var.Y3);
                    gk3Var.Y3 = null;
                    gk3Var.f5();
                    return;
                }
                return;
            case 2:
                gk3Var.z3(true);
                return;
            default:
                gk3Var.z3(true);
                return;
        }
    }
}
