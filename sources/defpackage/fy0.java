package defpackage;

import android.content.DialogInterface;
public final class fy0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final vhc b;
    public final boolean[] c;

    public fy0(vhc vhcVar, boolean[] zArr) {
        this.b = vhcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vhcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    vhcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public fy0(boolean[] zArr, vhc vhcVar) {
        this.c = zArr;
        this.b = vhcVar;
    }
}
