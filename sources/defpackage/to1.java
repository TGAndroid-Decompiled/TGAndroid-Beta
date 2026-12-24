package defpackage;

import android.content.DialogInterface;
public final class to1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final yx1 b;

    public to1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.Ac(false);
                return;
            default:
                yx1Var.Ac(false);
                return;
        }
    }
}
