package defpackage;

import android.content.DialogInterface;
public final class jn6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final on6 b;

    public jn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                on6Var.v0.finishFragment();
                return;
            default:
                on6Var.v0.finishFragment();
                return;
        }
    }
}
