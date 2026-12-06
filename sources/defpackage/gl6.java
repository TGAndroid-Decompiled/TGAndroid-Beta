package defpackage;

import android.content.DialogInterface;
public final class gl6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ll6 b;

    public gl6(ll6 ll6Var, byte b) {
        this.a = b;
        this.b = ll6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ll6 ll6Var = this.b;
        switch (b) {
            case 0:
                ll6Var.v0.finishFragment();
                return;
            default:
                ll6Var.v0.finishFragment();
                return;
        }
    }
}
