package defpackage;

import android.content.DialogInterface;
public final class ty0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final rfc b;
    public final boolean[] c;

    public ty0(rfc rfcVar, boolean[] zArr) {
        this.b = rfcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rfcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    rfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public ty0(boolean[] zArr, rfc rfcVar) {
        this.c = zArr;
        this.b = rfcVar;
    }
}
