package defpackage;

import android.content.DialogInterface;
public final class ux0 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final ngc b;
    public final boolean[] c;

    public ux0(ngc ngcVar, boolean[] zArr) {
        this.b = ngcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ngcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    ngcVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public ux0(boolean[] zArr, ngc ngcVar) {
        this.c = zArr;
        this.b = ngcVar;
    }
}
