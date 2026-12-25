package defpackage;

import android.content.DialogInterface;
public final class bu6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final fu6 b;

    public bu6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                fu6Var.y0.finishFragment();
                return;
            case 1:
                fu6Var.y0.finishFragment();
                return;
            case 2:
                fu6Var.y0.finishFragment();
                return;
            default:
                fu6Var.y0.finishFragment();
                return;
        }
    }
}
