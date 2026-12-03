package defpackage;

import android.content.DialogInterface;
public final class ry0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final pic b;
    public final boolean[] c;

    public ry0(pic picVar, boolean[] zArr) {
        this.b = picVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    picVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    picVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public ry0(boolean[] zArr, pic picVar) {
        this.c = zArr;
        this.b = picVar;
    }
}
