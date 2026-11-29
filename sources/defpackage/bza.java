package defpackage;

import android.content.DialogInterface;
public final class bza implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kfc b;
    public final boolean[] c;

    public bza(byte b, kfc kfcVar, boolean[] zArr) {
        this.a = b;
        this.b = kfcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    kfcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    kfcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    kfcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
