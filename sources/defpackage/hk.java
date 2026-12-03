package defpackage;

import android.net.Uri;
public final class hk implements Runnable {
    public final byte a;
    public final jk b;

    public hk(jk jkVar, byte b) {
        this.a = b;
        this.b = jkVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jk jkVar = this.b;
        switch (b) {
            case 0:
                jkVar.a.unregisterReceiver(jkVar.d);
                return;
            case 1:
                jkVar.a();
                return;
            default:
                Uri uri = jk.g;
                jkVar.b();
                return;
        }
    }
}
