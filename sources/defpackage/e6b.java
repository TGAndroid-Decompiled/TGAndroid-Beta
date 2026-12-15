package defpackage;

import android.content.DialogInterface;
public final class e6b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vmc b;
    public final boolean[] c;

    public e6b(byte b, vmc vmcVar, boolean[] zArr) {
        this.a = b;
        this.b = vmcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vmcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    vmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    vmcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
