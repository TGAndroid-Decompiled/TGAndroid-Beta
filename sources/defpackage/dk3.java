package defpackage;

import android.content.DialogInterface;
public final class dk3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zm3 b;

    public dk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.f4();
                return;
            case 1:
                if (zm3Var.b4 != null) {
                    zm3Var.getMessagesController().C4(0L, zm3Var.b4);
                    zm3Var.b4 = null;
                    zm3Var.o5();
                    return;
                }
                return;
            case 2:
                zm3Var.H3(true);
                return;
            default:
                zm3Var.H3(true);
                return;
        }
    }
}
