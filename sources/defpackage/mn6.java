package defpackage;

import android.content.DialogInterface;
public final class mn6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rn6 b;

    public mn6(rn6 rn6Var, byte b) {
        this.a = b;
        this.b = rn6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rn6 rn6Var = this.b;
        switch (b) {
            case 0:
                rn6Var.v0.finishFragment();
                return;
            default:
                rn6Var.v0.finishFragment();
                return;
        }
    }
}
