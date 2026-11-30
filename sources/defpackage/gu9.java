package defpackage;

import android.content.DialogInterface;
public final class gu9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vu9 b;

    public gu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.K0 = null;
                return;
            default:
                vu9Var.dismiss();
                return;
        }
    }
}
