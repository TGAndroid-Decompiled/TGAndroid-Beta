package defpackage;

import android.content.DialogInterface;
public final class ldb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final seb b;

    public ldb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.Y0.x(3, false);
                sebVar.r0 = null;
                return;
            default:
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
