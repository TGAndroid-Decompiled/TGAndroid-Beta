package defpackage;

import android.content.DialogInterface;
public final class um1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final cw1 b;

    public um1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.oc(false);
                return;
            default:
                cw1Var.oc(false);
                return;
        }
    }
}
