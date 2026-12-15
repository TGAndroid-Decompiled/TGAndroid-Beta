package defpackage;

import android.content.DialogInterface;
public final class c58 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final u58 b;

    public c58(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.s0(false);
                return;
            default:
                u58Var.s0(false);
                return;
        }
    }
}
