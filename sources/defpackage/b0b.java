package defpackage;

import android.content.DialogInterface;
public final class b0b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ggc b;
    public final boolean[] c;

    public b0b(byte b, ggc ggcVar, boolean[] zArr) {
        this.a = b;
        this.b = ggcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ggcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    ggcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    ggcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
