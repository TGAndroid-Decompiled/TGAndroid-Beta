package defpackage;

import android.content.DialogInterface;
public final class dib implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kjb b;

    public dib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.Y0.x(3, false);
                kjbVar.r0 = null;
                return;
            default:
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
