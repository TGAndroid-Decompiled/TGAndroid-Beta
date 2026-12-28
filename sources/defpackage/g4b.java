package defpackage;

import android.content.DialogInterface;
public final class g4b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final w7f b;
    public final boolean[] c;

    public g4b(byte b, w7f w7fVar, boolean[] zArr) {
        this.a = b;
        this.b = w7fVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    w7fVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    w7fVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    w7fVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
