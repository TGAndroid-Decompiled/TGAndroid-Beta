package defpackage;

import android.content.DialogInterface;
public final class v3b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final fkc b;
    public final boolean[] c;

    public v3b(byte b, fkc fkcVar, boolean[] zArr) {
        this.a = b;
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
                    fkcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
