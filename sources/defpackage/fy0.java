package defpackage;

import android.content.DialogInterface;
public final class fy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final phc b;
    public final boolean[] c;

    public fy0(phc phcVar, boolean[] zArr) {
        this.b = phcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    phcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    phcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public fy0(boolean[] zArr, phc phcVar) {
        this.c = zArr;
        this.b = phcVar;
    }
}
