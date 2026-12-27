package defpackage;

import android.content.DialogInterface;
public final class ad8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final sd8 b;

    public ad8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.s0(false);
                return;
            default:
                sd8Var.s0(false);
                return;
        }
    }
}
