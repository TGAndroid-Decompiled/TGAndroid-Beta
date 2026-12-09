package defpackage;

import android.content.DialogInterface;
public final class r4b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final zkc b;
    public final boolean[] c;

    public r4b(byte b, zkc zkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zkcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zkcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    zkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
