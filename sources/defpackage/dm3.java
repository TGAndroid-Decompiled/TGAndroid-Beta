package defpackage;

import android.content.DialogInterface;
public final class dm3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bp3 b;

    public dm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.f4();
                return;
            case 1:
                if (bp3Var.b4 != null) {
                    bp3Var.getMessagesController().w4(0L, bp3Var.b4);
                    bp3Var.b4 = null;
                    bp3Var.o5();
                    return;
                }
                return;
            case 2:
                bp3Var.H3(true);
                return;
            default:
                bp3Var.H3(true);
                return;
        }
    }
}
