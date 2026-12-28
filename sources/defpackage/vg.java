package defpackage;

import android.content.DialogInterface;
public final class vg implements DialogInterface.OnShowListener {
    public final byte a;
    public final pk b;

    public vg(pk pkVar, byte b) {
        this.a = b;
        this.b = pkVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                pkVar.requestFocus();
                nm.J3(pkVar);
                return;
            case 1:
                pkVar.requestFocus();
                nm.J3(pkVar);
                return;
            default:
                nm.h3(new b1(pkVar, (byte) 14));
                return;
        }
    }
}
