package defpackage;

import android.content.DialogInterface;
public final class lkb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rlb b;

    public lkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.b1.x(3, false);
                rlbVar.u0 = null;
                return;
            default:
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
