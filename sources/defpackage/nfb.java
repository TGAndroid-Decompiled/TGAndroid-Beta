package defpackage;

import android.content.DialogInterface;
public final class nfb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ugb b;

    public nfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.Y0.x(3, false);
                ugbVar.r0 = null;
                return;
            default:
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
