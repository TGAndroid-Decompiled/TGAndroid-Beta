package defpackage;

import android.content.DialogInterface;
public final class bl6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final gl6 b;

    public bl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                gl6Var.v0.finishFragment();
                return;
            default:
                gl6Var.v0.finishFragment();
                return;
        }
    }
}
