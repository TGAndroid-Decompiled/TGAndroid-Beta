package defpackage;

import android.content.DialogInterface;
public final class iv9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xv9 b;

    public iv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.K0 = null;
                return;
            default:
                xv9Var.dismiss();
                return;
        }
    }
}
