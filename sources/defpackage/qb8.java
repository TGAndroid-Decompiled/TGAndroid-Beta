package defpackage;

import android.content.DialogInterface;
public final class qb8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ic8 b;

    public qb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.s0(false);
                return;
            default:
                ic8Var.s0(false);
                return;
        }
    }
}
