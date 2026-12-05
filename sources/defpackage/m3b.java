package defpackage;

import android.content.DialogInterface;
public final class m3b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yjc b;
    public final boolean[] c;

    public m3b(byte b, yjc yjcVar, boolean[] zArr) {
        this.a = b;
        this.b = yjcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yjcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    yjcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    yjcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
