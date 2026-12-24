package defpackage;

import android.content.DialogInterface;
public final class s68 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final l78 b;

    public s68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.s0(false);
                return;
            default:
                l78Var.s0(false);
                return;
        }
    }
}
