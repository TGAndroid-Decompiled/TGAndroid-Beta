package defpackage;

import android.content.DialogInterface;
public final class g58 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final y58 b;

    public g58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.s0(false);
                return;
            default:
                y58Var.s0(false);
                return;
        }
    }
}
