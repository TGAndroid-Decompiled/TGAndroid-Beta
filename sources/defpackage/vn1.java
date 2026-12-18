package defpackage;

import android.content.DialogInterface;
public final class vn1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final zw1 b;

    public vn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.vc(false);
                return;
            default:
                zw1Var.vc(false);
                return;
        }
    }
}
