package defpackage;

import android.net.Uri;
public final class gk implements Runnable {
    public final byte a;
    public final ik b;

    public gk(ik ikVar, byte b) {
        this.a = b;
        this.b = ikVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                ikVar.a.unregisterReceiver(ikVar.d);
                return;
            case 1:
                ikVar.a();
                return;
            default:
                Uri uri = ik.g;
                ikVar.b();
                return;
        }
    }
}
