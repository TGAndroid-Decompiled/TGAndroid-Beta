package defpackage;

import android.content.DialogInterface;
public final class rk6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final wk6 b;

    public rk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                wk6Var.v0.finishFragment();
                return;
            default:
                wk6Var.v0.finishFragment();
                return;
        }
    }
}
