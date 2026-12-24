package defpackage;

import android.content.DialogInterface;
public final class bo6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final fo6 b;

    public bo6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                fo6Var.v0.finishFragment();
                return;
            case 1:
                fo6Var.v0.finishFragment();
                return;
            case 2:
                fo6Var.v0.finishFragment();
                return;
            default:
                fo6Var.v0.finishFragment();
                return;
        }
    }
}
