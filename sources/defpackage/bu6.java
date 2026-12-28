package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class bu6 implements Runnable {
    public final byte a;
    public final d8f b;
    public final Uri c;

    public bu6(d8f d8fVar, Uri uri, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                d8fVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                d8fVar.a(uri);
                return;
        }
    }
}
