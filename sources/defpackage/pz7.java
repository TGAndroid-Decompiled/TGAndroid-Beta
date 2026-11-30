package defpackage;

import android.content.DialogInterface;
public final class pz7 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final h08 b;

    public pz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.y0(false);
                return;
            default:
                h08Var.y0(false);
                return;
        }
    }
}
