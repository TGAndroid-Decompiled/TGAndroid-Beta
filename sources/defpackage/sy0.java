package defpackage;

import android.content.DialogInterface;
public final class sy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final fkc b;
    public final boolean[] c;

    public sy0(fkc fkcVar, boolean[] zArr) {
        this.b = fkcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public sy0(boolean[] zArr, fkc fkcVar) {
        this.c = zArr;
        this.b = fkcVar;
    }
}
