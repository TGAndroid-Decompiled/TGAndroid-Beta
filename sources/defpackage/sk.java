package defpackage;

import android.net.Uri;
public final class sk implements Runnable {
    public final byte a;
    public final uk b;

    public sk(uk ukVar, byte b) {
        this.a = b;
        this.b = ukVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk ukVar = this.b;
        switch (b) {
            case 0:
                ukVar.a.unregisterReceiver(ukVar.d);
                return;
            case 1:
                ukVar.a();
                return;
            default:
                Uri uri = uk.g;
                ukVar.b();
                return;
        }
    }
}
