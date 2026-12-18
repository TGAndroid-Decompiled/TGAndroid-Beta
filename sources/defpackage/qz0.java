package defpackage;

import android.content.DialogInterface;
public final class qz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final yvc b;
    public final boolean[] c;

    public qz0(yvc yvcVar, boolean[] zArr) {
        this.b = yvcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yvcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    yvcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public qz0(boolean[] zArr, yvc yvcVar) {
        this.c = zArr;
        this.b = yvcVar;
    }
}
