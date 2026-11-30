package defpackage;

import android.content.DialogInterface;
public final class iy7 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final az7 b;

    public iy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.y0(false);
                return;
            default:
                az7Var.y0(false);
                return;
        }
    }
}
