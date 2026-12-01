package defpackage;

import android.content.DialogInterface;
public final class ofb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vgb b;

    public ofb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.Y0.x(3, false);
                vgbVar.r0 = null;
                return;
            default:
                kgb kgbVar = vgbVar.Y0;
                if (kgbVar != null) {
                    kgbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
