package defpackage;

import android.content.DialogInterface;
public final class hn6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final mn6 b;

    public hn6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                mn6Var.v0.finishFragment();
                return;
            default:
                mn6Var.v0.finishFragment();
                return;
        }
    }
}
