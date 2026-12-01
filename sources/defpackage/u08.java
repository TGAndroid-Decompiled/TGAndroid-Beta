package defpackage;

import android.content.DialogInterface;
public final class u08 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final m18 b;

    public u08(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.y0(false);
                return;
            default:
                m18Var.y0(false);
                return;
        }
    }
}
