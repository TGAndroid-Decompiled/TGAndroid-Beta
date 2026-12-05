package defpackage;

import android.content.DialogInterface;
public final class hx9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wx9 b;

    public hx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.K0 = null;
                return;
            default:
                wx9Var.dismiss();
                return;
        }
    }
}
