package defpackage;

import android.content.DialogInterface;
public final class gkb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nlb b;

    public gkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.Y0.x(3, false);
                nlbVar.r0 = null;
                return;
            default:
                clb clbVar = nlbVar.Y0;
                if (clbVar != null) {
                    clbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
