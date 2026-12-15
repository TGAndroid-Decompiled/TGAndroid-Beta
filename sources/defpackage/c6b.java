package defpackage;

import android.content.DialogInterface;
public final class c6b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final smc b;
    public final boolean[] c;

    public c6b(byte b, smc smcVar, boolean[] zArr) {
        this.a = b;
        this.b = smcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    smcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    smcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    smcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
