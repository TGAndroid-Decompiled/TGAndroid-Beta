package defpackage;

import android.content.DialogInterface;
public final class cz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final qmc b;
    public final boolean[] c;

    public cz0(qmc qmcVar, boolean[] zArr) {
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
                    qmcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    qmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public cz0(boolean[] zArr, qmc qmcVar) {
        this.c = zArr;
        this.b = qmcVar;
    }
}
