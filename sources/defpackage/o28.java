package defpackage;

import android.content.DialogInterface;
public final class o28 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final g38 b;

    public o28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.s0(false);
                return;
            default:
                g38Var.s0(false);
                return;
        }
    }
}
