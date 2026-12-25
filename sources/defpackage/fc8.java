package defpackage;

import android.content.DialogInterface;
public final class fc8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xc8 b;

    public fc8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.s0(false);
                return;
            default:
                xc8Var.s0(false);
                return;
        }
    }
}
