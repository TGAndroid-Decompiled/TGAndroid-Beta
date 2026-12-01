package defpackage;

import android.content.DialogInterface;
public final class g1b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ohc b;
    public final boolean[] c;

    public g1b(byte b, ohc ohcVar, boolean[] zArr) {
        this.a = b;
        this.b = ohcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ohcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    ohcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    ohcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
