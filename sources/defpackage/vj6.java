package defpackage;

import android.content.DialogInterface;
public final class vj6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ak6 b;

    public vj6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.v0.finishFragment();
                return;
            default:
                ak6Var.v0.finishFragment();
                return;
        }
    }
}
