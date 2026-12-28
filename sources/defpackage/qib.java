package defpackage;

import android.content.DialogInterface;
public final class qib implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xjb b;

    public qib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.b1.x(3, false);
                xjbVar.u0 = null;
                return;
            default:
                mjb mjbVar = xjbVar.b1;
                if (mjbVar != null) {
                    mjbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
