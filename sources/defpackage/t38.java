package defpackage;

import android.content.DialogInterface;
public final class t38 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final m48 b;

    public t38(m48 m48Var, byte b) {
        this.a = b;
        this.b = m48Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.s0(false);
                return;
            default:
                m48Var.s0(false);
                return;
        }
    }
}
