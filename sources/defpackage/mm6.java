package defpackage;

import android.content.DialogInterface;
public final class mm6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final qm6 b;

    public mm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                qm6Var.v0.finishFragment();
                return;
            default:
                qm6Var.v0.finishFragment();
                return;
        }
    }
}
