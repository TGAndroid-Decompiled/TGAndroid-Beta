package defpackage;

import android.content.DialogInterface;
public final class th6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yh6 b;

    public th6(yh6 yh6Var, byte b) {
        this.a = b;
        this.b = yh6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yh6 yh6Var = this.b;
        switch (b) {
            case 0:
                yh6Var.v0.finishFragment();
                return;
            default:
                yh6Var.v0.finishFragment();
                return;
        }
    }
}
