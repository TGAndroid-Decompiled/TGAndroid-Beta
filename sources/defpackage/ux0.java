package defpackage;

import android.content.DialogInterface;
public final class ux0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final gfc b;
    public final boolean[] c;

    public ux0(gfc gfcVar, boolean[] zArr) {
        this.b = gfcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    gfcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    gfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public ux0(boolean[] zArr, gfc gfcVar) {
        this.c = zArr;
        this.b = gfcVar;
    }
}
