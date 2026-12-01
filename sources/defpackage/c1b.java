package defpackage;

import android.content.DialogInterface;
public final class c1b implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ihc b;
    public final boolean[] c;

    public c1b(byte b, ihc ihcVar, boolean[] zArr) {
        this.a = b;
        this.b = ihcVar;
        this.c = zArr;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ihc ihcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ihcVar.a(0L, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0]) {
                    ihcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    ihcVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
        }
    }
}
