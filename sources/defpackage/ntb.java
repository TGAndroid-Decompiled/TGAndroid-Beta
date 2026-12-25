package defpackage;

import android.content.DialogInterface;
public final class ntb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final uub b;

    public ntb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.b1.x(3, false);
                uubVar.u0 = null;
                return;
            default:
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
