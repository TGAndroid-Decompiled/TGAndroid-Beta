package defpackage;

import android.content.DialogInterface;
public final class k18 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final c28 b;

    public k18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.A0(false);
                return;
            default:
                c28Var.A0(false);
                return;
        }
    }
}
