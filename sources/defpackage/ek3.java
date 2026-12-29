package defpackage;

import android.content.DialogInterface;
public final class ek3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final an3 b;

    public ek3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.f4();
                return;
            case 1:
                if (an3Var.b4 != null) {
                    an3Var.getMessagesController().A4(0L, an3Var.b4);
                    an3Var.b4 = null;
                    an3Var.o5();
                    return;
                }
                return;
            case 2:
                an3Var.H3(true);
                return;
            default:
                an3Var.H3(true);
                return;
        }
    }
}
