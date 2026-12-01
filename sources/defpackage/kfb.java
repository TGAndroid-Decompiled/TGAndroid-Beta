package defpackage;

import android.content.DialogInterface;
public final class kfb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rgb b;

    public kfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.Y0.x(3, false);
                rgbVar.r0 = null;
                return;
            default:
                ggb ggbVar = rgbVar.Y0;
                if (ggbVar != null) {
                    ggbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
