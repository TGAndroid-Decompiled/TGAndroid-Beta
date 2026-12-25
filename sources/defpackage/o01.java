package defpackage;

import android.content.DialogInterface;
public final class o01 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final cxc b;
    public final boolean[] c;

    public o01(cxc cxcVar, boolean[] zArr) {
        this.b = cxcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cxcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    cxcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public o01(boolean[] zArr, cxc cxcVar) {
        this.c = zArr;
        this.b = cxcVar;
    }
}
