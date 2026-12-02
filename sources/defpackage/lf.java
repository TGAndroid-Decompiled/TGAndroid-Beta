package defpackage;

import android.content.DialogInterface;
public final class lf implements DialogInterface.OnShowListener {
    public final byte a;
    public final pj b;

    public lf(pj pjVar, byte b) {
        this.a = b;
        this.b = pjVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        pj pjVar = this.b;
        switch (b) {
            case 0:
                pjVar.requestFocus();
                ol.F3(pjVar);
                return;
            case 1:
                pjVar.requestFocus();
                ol.F3(pjVar);
                return;
            default:
                ol.d3(new c1(pjVar, (byte) 10));
                return;
        }
    }
}
