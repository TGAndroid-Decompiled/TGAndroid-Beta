package defpackage;

import android.content.DialogInterface;
public final class b6b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final qmc b;
    public final boolean[] c;

    public b6b(byte b, qmc qmcVar, boolean[] zArr) {
        this.a = b;
        this.b = qmcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qmcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    qmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    qmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
