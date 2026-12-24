package defpackage;

import android.net.Uri;
public final class ul implements Runnable {
    public final byte a;
    public final wl b;

    public ul(wl wlVar, byte b) {
        this.a = b;
        this.b = wlVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl wlVar = this.b;
        switch (b) {
            case 0:
                wlVar.a.unregisterReceiver(wlVar.d);
                return;
            case 1:
                wlVar.a();
                return;
            default:
                Uri uri = wl.g;
                wlVar.b();
                return;
        }
    }
}
