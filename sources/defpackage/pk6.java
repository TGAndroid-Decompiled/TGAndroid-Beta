package defpackage;

import android.content.DialogInterface;
public final class pk6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final uk6 b;

    public pk6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                uk6Var.v0.finishFragment();
                return;
            default:
                uk6Var.v0.finishFragment();
                return;
        }
    }
}
