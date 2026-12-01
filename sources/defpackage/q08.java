package defpackage;

import android.content.DialogInterface;
public final class q08 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final i18 b;

    public q08(i18 i18Var, byte b) {
        this.a = b;
        this.b = i18Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.y0(false);
                return;
            default:
                i18Var.y0(false);
                return;
        }
    }
}
