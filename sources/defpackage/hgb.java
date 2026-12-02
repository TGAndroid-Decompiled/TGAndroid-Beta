package defpackage;

import android.content.DialogInterface;
public final class hgb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ohb b;

    public hgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.Y0.x(3, false);
                ohbVar.r0 = null;
                return;
            default:
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
