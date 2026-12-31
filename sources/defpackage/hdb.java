package defpackage;

import android.content.DialogInterface;
public final class hdb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final neb b;

    public hdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.b1.x(3, false);
                nebVar.u0 = null;
                return;
            default:
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
