package defpackage;

import android.content.DialogInterface;
public final class jeb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final qfb b;

    public jeb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.Y0.x(3, false);
                qfbVar.r0 = null;
                return;
            default:
                ffb ffbVar = qfbVar.Y0;
                if (ffbVar != null) {
                    ffbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
