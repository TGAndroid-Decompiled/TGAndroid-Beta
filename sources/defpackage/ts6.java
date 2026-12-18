package defpackage;

import android.content.DialogInterface;
public final class ts6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ys6 b;

    public ts6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                ys6Var.y0.finishFragment();
                return;
            default:
                ys6Var.y0.finishFragment();
                return;
        }
    }
}
