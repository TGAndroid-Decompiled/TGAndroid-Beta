package defpackage;

import android.content.DialogInterface;
public final class ht9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wt9 b;

    public ht9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.K0 = null;
                return;
            default:
                wt9Var.dismiss();
                return;
        }
    }
}
