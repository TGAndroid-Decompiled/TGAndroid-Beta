package defpackage;

import android.content.DialogInterface;
public final class ty7 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final mz7 b;

    public ty7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.y0(false);
                return;
            default:
                mz7Var.y0(false);
                return;
        }
    }
}
