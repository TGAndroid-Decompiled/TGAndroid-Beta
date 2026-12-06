package defpackage;

import android.content.DialogInterface;
public final class sf implements DialogInterface.OnShowListener {
    public final byte a;
    public final wj b;

    public sf(wj wjVar, byte b) {
        this.a = b;
        this.b = wjVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        wj wjVar = this.b;
        switch (b) {
            case 0:
                wjVar.requestFocus();
                ul.G3(wjVar);
                return;
            case 1:
                wjVar.requestFocus();
                ul.G3(wjVar);
                return;
            default:
                ul.e3(new c1(wjVar, (byte) 10));
                return;
        }
    }
}
