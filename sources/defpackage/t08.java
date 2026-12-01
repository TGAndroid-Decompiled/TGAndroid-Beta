package defpackage;

import android.content.DialogInterface;
public final class t08 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final l18 b;

    public t08(l18 l18Var, byte b) {
        this.a = b;
        this.b = l18Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.y0(false);
                return;
            default:
                l18Var.y0(false);
                return;
        }
    }
}
