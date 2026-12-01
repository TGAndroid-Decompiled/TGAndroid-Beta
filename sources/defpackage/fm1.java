package defpackage;

import android.content.DialogInterface;
public final class fm1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ov1 b;

    public fm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.nc(false);
                return;
            default:
                ov1Var.nc(false);
                return;
        }
    }
}
