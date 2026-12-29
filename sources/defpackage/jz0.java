package defpackage;

import android.content.DialogInterface;
public final class jz0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final ubf b;
    public final boolean[] c;

    public jz0(ubf ubfVar, boolean[] zArr) {
        this.b = ubfVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ubfVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    ubfVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public jz0(boolean[] zArr, ubf ubfVar) {
        this.c = zArr;
        this.b = ubfVar;
    }
}
