package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class au6 implements Runnable {
    public final byte a;
    public final cnc b;
    public final Uri c;

    public au6(cnc cncVar, Uri uri, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                cncVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                cncVar.a(uri);
                return;
        }
    }
}
