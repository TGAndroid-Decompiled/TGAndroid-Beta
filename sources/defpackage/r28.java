package defpackage;

import android.content.DialogInterface;
public final class r28 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final j38 b;

    public r28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.A0(false);
                return;
            default:
                j38Var.A0(false);
                return;
        }
    }
}
