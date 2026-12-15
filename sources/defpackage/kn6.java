package defpackage;

import android.content.DialogInterface;
public final class kn6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final pn6 b;

    public kn6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                pn6Var.v0.finishFragment();
                return;
            default:
                pn6Var.v0.finishFragment();
                return;
        }
    }
}
