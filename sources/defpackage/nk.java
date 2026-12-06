package defpackage;

import android.net.Uri;
public final class nk implements Runnable {
    public final byte a;
    public final pk b;

    public nk(pk pkVar, byte b) {
        this.a = b;
        this.b = pkVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                pkVar.a.unregisterReceiver(pkVar.d);
                return;
            case 1:
                pkVar.a();
                return;
            default:
                Uri uri = pk.g;
                pkVar.b();
                return;
        }
    }
}
