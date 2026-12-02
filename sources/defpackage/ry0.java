package defpackage;

import android.content.DialogInterface;
public final class ry0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final qic b;
    public final boolean[] c;

    public ry0(qic qicVar, boolean[] zArr) {
        this.b = qicVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qicVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    qicVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public ry0(boolean[] zArr, qic qicVar) {
        this.c = zArr;
        this.b = qicVar;
    }
}
