package defpackage;

import android.content.DialogInterface;
public final class jv9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yv9 b;

    public jv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.K0 = null;
                return;
            default:
                yv9Var.dismiss();
                return;
        }
    }
}
