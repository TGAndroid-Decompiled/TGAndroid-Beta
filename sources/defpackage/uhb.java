package defpackage;

import android.content.DialogInterface;
public final class uhb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bjb b;

    public uhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.Y0.x(3, false);
                bjbVar.r0 = null;
                return;
            default:
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
