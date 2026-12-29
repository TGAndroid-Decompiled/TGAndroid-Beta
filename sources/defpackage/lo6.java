package defpackage;

import android.content.DialogInterface;
public final class lo6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final po6 b;

    public lo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.y0.finishFragment();
                return;
            case 1:
                po6Var.y0.finishFragment();
                return;
            case 2:
                po6Var.y0.finishFragment();
                return;
            default:
                po6Var.y0.finishFragment();
                return;
        }
    }
}
