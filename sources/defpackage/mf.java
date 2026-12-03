package defpackage;

import android.content.DialogInterface;
public final class mf implements DialogInterface.OnShowListener {
    public final byte a;
    public final qj b;

    public mf(qj qjVar, byte b) {
        this.a = b;
        this.b = qjVar;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        qj qjVar = this.b;
        switch (b) {
            case 0:
                qjVar.requestFocus();
                pl.G3(qjVar);
                return;
            case 1:
                qjVar.requestFocus();
                pl.G3(qjVar);
                return;
            default:
                pl.e3(new c1(qjVar, (byte) 10));
                return;
        }
    }
}
