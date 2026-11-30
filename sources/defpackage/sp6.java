package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class sp6 implements Runnable {
    public final byte a;
    public final ngc b;
    public final Uri c;

    public sp6(ngc ngcVar, Uri uri, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ngcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ngcVar.a(uri);
                return;
        }
    }
}
