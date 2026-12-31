package defpackage;

import android.content.DialogInterface;
public final class uk6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yk6 b;

    public uk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.y0.finishFragment();
                return;
            case 1:
                yk6Var.y0.finishFragment();
                return;
            case 2:
                yk6Var.y0.finishFragment();
                return;
            default:
                yk6Var.y0.finishFragment();
                return;
        }
    }
}
