package defpackage;

import android.content.DialogInterface;
public final class j01 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final qhe b;
    public final boolean[] c;

    public j01(qhe qheVar, boolean[] zArr) {
        this.b = qheVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public j01(boolean[] zArr, qhe qheVar) {
        this.c = zArr;
        this.b = qheVar;
    }
}
