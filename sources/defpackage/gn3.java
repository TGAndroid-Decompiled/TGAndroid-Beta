package defpackage;

import android.content.DialogInterface;
public final class gn3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final eq3 b;

    public gn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.f4();
                return;
            case 1:
                if (eq3Var.b4 != null) {
                    eq3Var.getMessagesController().B4(0L, eq3Var.b4);
                    eq3Var.b4 = null;
                    eq3Var.o5();
                    return;
                }
                return;
            case 2:
                eq3Var.H3(true);
                return;
            default:
                eq3Var.H3(true);
                return;
        }
    }
}
