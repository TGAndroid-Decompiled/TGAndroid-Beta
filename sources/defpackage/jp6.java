package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class jp6 implements Runnable {
    public final byte a;
    public final rfc b;
    public final Uri c;

    public jp6(rfc rfcVar, Uri uri, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                rfcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                rfcVar.a(uri);
                return;
        }
    }
}
