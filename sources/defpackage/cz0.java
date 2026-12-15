package defpackage;

import android.content.DialogInterface;
public final class cz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final zmc b;
    public final boolean[] c;

    public cz0(zmc zmcVar, boolean[] zArr) {
        this.b = zmcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zmcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public cz0(boolean[] zArr, zmc zmcVar) {
        this.c = zArr;
        this.b = zmcVar;
    }
}
