package defpackage;

import android.content.DialogInterface;
public final class nm6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rm6 b;

    public nm6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                rm6Var.v0.finishFragment();
                return;
            default:
                rm6Var.v0.finishFragment();
                return;
        }
    }
}
