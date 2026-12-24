package defpackage;

import android.content.DialogInterface;
public final class p01 implements DialogInterface.OnDismissListener {
    public final byte a = 1;
    public final kyc b;
    public final boolean[] c;

    public p01(kyc kycVar, boolean[] zArr) {
        this.b = kycVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    kycVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    kycVar.a(Boolean.FALSE);
                    return;
                }
                return;
        }
    }

    public p01(boolean[] zArr, kyc kycVar) {
        this.c = zArr;
        this.b = kycVar;
    }
}
