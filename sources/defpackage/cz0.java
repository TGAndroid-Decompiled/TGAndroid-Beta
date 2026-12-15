package defpackage;

import android.content.DialogInterface;
public final class cz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final cnc b;
    public final boolean[] c;

    public cz0(cnc cncVar, boolean[] zArr) {
        this.b = cncVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cncVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    cncVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public cz0(boolean[] zArr, cnc cncVar) {
        this.c = zArr;
        this.b = cncVar;
    }
}
