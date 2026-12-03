package defpackage;

import android.content.DialogInterface;
public final class j18 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final b28 b;

    public j18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.A0(false);
                return;
            default:
                b28Var.A0(false);
                return;
        }
    }
}
