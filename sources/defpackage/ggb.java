package defpackage;

import android.content.DialogInterface;
public final class ggb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nhb b;

    public ggb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.Y0.x(3, false);
                nhbVar.r0 = null;
                return;
            default:
                chb chbVar = nhbVar.Y0;
                if (chbVar != null) {
                    chbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
