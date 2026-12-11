package defpackage;

import android.content.DialogInterface;
public final class m4b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final qkc b;
    public final boolean[] c;

    public m4b(byte b, qkc qkcVar, boolean[] zArr) {
        this.a = b;
        this.b = qkcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qkcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    qkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    qkcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
