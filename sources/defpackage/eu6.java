package defpackage;

import android.content.DialogInterface;
public final class eu6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final iu6 b;

    public eu6(iu6 iu6Var, byte b) {
        this.a = b;
        this.b = iu6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.y0.finishFragment();
                return;
            case 1:
                iu6Var.y0.finishFragment();
                return;
            case 2:
                iu6Var.y0.finishFragment();
                return;
            default:
                iu6Var.y0.finishFragment();
                return;
        }
    }
}
