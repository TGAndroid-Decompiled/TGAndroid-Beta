package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class pq6 implements Runnable {
    public final byte a;
    public final phc b;
    public final Uri c;

    public pq6(phc phcVar, Uri uri, byte b) {
        this.a = b;
        this.b = phcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                phcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                phcVar.a(uri);
                return;
        }
    }
}
