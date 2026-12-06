package defpackage;

import android.content.DialogInterface;
public final class sx9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final hy9 b;

    public sx9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.K0 = null;
                return;
            default:
                hy9Var.dismiss();
                return;
        }
    }
}
