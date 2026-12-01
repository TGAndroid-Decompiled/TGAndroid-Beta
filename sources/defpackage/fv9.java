package defpackage;

import android.content.DialogInterface;
public final class fv9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final uv9 b;

    public fv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.K0 = null;
                return;
            default:
                uv9Var.dismiss();
                return;
        }
    }
}
