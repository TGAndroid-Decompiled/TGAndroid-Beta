package defpackage;

import android.net.Uri;
public final class uk implements Runnable {
    public final byte a;
    public final wk b;

    public uk(wk wkVar, byte b) {
        this.a = b;
        this.b = wkVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk wkVar = this.b;
        switch (b) {
            case 0:
                wkVar.a.unregisterReceiver(wkVar.d);
                return;
            case 1:
                wkVar.a();
                return;
            default:
                Uri uri = wk.g;
                wkVar.b();
                return;
        }
    }
}
