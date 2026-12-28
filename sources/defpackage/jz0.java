package defpackage;

import android.content.DialogInterface;
public final class jz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final d8f b;
    public final boolean[] c;

    public jz0(d8f d8fVar, boolean[] zArr) {
        this.b = d8fVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    d8fVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    d8fVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public jz0(boolean[] zArr, d8f d8fVar) {
        this.c = zArr;
        this.b = d8fVar;
    }
}
