package defpackage;

import android.content.DialogInterface;
public final class qn6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final un6 b;

    public qn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                un6Var.y0.finishFragment();
                return;
            case 1:
                un6Var.y0.finishFragment();
                return;
            case 2:
                un6Var.y0.finishFragment();
                return;
            default:
                un6Var.y0.finishFragment();
                return;
        }
    }
}
