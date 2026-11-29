package defpackage;

import android.content.DialogInterface;
public final class eg implements DialogInterface.OnShowListener {
    public final byte a;
    public final ik b;

    public eg(ik ikVar, byte b) {
        this.a = b;
        this.b = ikVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                ikVar.requestFocus();
                hm.E3(ikVar);
                return;
            case 1:
                ikVar.requestFocus();
                hm.E3(ikVar);
                return;
            default:
                hm.c3(new c1(ikVar, (byte) 12));
                return;
        }
    }
}
