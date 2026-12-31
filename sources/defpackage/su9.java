package defpackage;

import android.content.DialogInterface;
public final class su9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ev9 b;

    public su9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.dismiss();
                return;
            default:
                ev9Var.N0 = null;
                return;
        }
    }
}
