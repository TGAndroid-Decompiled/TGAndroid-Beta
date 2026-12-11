package defpackage;

import android.content.DialogInterface;
public final class uib implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bkb b;

    public uib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.Y0.x(3, false);
                bkbVar.r0 = null;
                return;
            default:
                qjb qjbVar = bkbVar.Y0;
                if (qjbVar != null) {
                    qjbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
