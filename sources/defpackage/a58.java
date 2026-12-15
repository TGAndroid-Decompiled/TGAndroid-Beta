package defpackage;

import android.content.DialogInterface;
public final class a58 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final s58 b;

    public a58(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.s0(false);
                return;
            default:
                s58Var.s0(false);
                return;
        }
    }
}
