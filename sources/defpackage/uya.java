package defpackage;

import android.content.DialogInterface;
public final class uya implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zec b;
    public final boolean[] c;

    public uya(byte b, zec zecVar, boolean[] zArr) {
        this.a = b;
        this.b = zecVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zecVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    zecVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zecVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
