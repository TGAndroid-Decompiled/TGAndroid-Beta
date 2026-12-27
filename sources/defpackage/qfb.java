package defpackage;

import android.content.DialogInterface;
public final class qfb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jhe b;
    public final boolean[] c;

    public qfb(byte b, jhe jheVar, boolean[] zArr) {
        this.a = b;
        this.b = jheVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jheVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    jheVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    jheVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
