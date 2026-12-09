package defpackage;

import android.content.DialogInterface;
public final class oy9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final dz9 b;

    public oy9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.K0 = null;
                return;
            default:
                dz9Var.dismiss();
                return;
        }
    }
}
