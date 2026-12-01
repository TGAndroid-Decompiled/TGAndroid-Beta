package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class pq6 implements Runnable {
    public final byte a;
    public final vhc b;
    public final Uri c;

    public pq6(vhc vhcVar, Uri uri, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                vhcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                vhcVar.a(uri);
                return;
        }
    }
}
