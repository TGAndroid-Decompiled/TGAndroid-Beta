package defpackage;

import android.content.DialogInterface;
public final class kz9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zz9 b;

    public kz9(zz9 zz9Var, byte b) {
        this.a = b;
        this.b = zz9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zz9 zz9Var = this.b;
        switch (b) {
            case 0:
                zz9Var.K0 = null;
                return;
            default:
                zz9Var.dismiss();
                return;
        }
    }
}
