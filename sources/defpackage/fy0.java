package defpackage;

import android.content.DialogInterface;
public final class fy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final shc b;
    public final boolean[] c;

    public fy0(shc shcVar, boolean[] zArr) {
        this.b = shcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    shcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    shcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public fy0(boolean[] zArr, shc shcVar) {
        this.c = zArr;
        this.b = shcVar;
    }
}
