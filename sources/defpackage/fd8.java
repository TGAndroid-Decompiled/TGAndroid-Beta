package defpackage;

import android.content.DialogInterface;
public final class fd8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xd8 b;

    public fd8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.s0(false);
                return;
            default:
                xd8Var.s0(false);
                return;
        }
    }
}
