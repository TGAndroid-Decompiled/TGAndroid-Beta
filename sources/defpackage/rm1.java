package defpackage;

import android.content.DialogInterface;
public final class rm1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final zv1 b;

    public rm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.qc(false);
                return;
            default:
                zv1Var.qc(false);
                return;
        }
    }
}
