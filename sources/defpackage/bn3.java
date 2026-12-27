package defpackage;

import android.content.DialogInterface;
public final class bn3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zp3 b;

    public bn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.f4();
                return;
            case 1:
                if (zp3Var.b4 != null) {
                    zp3Var.getMessagesController().C4(0L, zp3Var.b4);
                    zp3Var.b4 = null;
                    zp3Var.o5();
                    return;
                }
                return;
            case 2:
                zp3Var.H3(true);
                return;
            default:
                zp3Var.H3(true);
                return;
        }
    }
}
