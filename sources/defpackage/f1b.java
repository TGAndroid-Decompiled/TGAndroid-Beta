package defpackage;

import android.content.DialogInterface;
public final class f1b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final lhc b;
    public final boolean[] c;

    public f1b(byte b, lhc lhcVar, boolean[] zArr) {
        this.a = b;
        this.b = lhcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    lhcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    lhcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    lhcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
