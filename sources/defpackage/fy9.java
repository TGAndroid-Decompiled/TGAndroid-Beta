package defpackage;

import android.content.DialogInterface;
public final class fy9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final uy9 b;

    public fy9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.K0 = null;
                return;
            default:
                uy9Var.dismiss();
                return;
        }
    }
}
