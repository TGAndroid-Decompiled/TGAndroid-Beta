package defpackage;

import android.content.DialogInterface;
public final class eub implements DialogInterface.OnDismissListener {
    public final byte a;
    public final lvb b;

    public eub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.b1.x(3, false);
                lvbVar.u0 = null;
                return;
            default:
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
