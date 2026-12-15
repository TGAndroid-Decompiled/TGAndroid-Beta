package defpackage;

import android.content.DialogInterface;
public final class qkb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xlb b;

    public qkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.Y0.x(3, false);
                xlbVar.r0 = null;
                return;
            default:
                mlb mlbVar = xlbVar.Y0;
                if (mlbVar != null) {
                    mlbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
