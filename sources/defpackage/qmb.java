package defpackage;

import android.content.DialogInterface;
public final class qmb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xnb b;

    public qmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.Y0.x(3, false);
                xnbVar.r0 = null;
                return;
            default:
                nnb nnbVar = xnbVar.Y0;
                if (nnbVar != null) {
                    nnbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
