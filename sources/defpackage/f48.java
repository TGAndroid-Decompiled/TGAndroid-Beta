package defpackage;

import android.content.DialogInterface;
public final class f48 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final y48 b;

    public f48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.s0(false);
                return;
            default:
                y48Var.s0(false);
                return;
        }
    }
}
