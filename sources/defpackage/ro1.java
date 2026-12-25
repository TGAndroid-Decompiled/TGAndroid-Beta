package defpackage;

import android.content.DialogInterface;
public final class ro1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final wx1 b;

    public ro1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.Bc(false);
                return;
            default:
                wx1Var.Bc(false);
                return;
        }
    }
}
