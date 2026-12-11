package defpackage;

import android.content.DialogInterface;
public final class cz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final xkc b;
    public final boolean[] c;

    public cz0(xkc xkcVar, boolean[] zArr) {
        this.b = xkcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    xkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    xkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public cz0(boolean[] zArr, xkc xkcVar) {
        this.c = zArr;
        this.b = xkcVar;
    }
}
