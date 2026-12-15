package defpackage;

import android.content.DialogInterface;
public final class nkb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ulb b;

    public nkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.Y0.x(3, false);
                ulbVar.r0 = null;
                return;
            default:
                jlb jlbVar = ulbVar.Y0;
                if (jlbVar != null) {
                    jlbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
