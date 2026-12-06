package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class bs6 implements Runnable {
    public final byte a;
    public final mkc b;
    public final Uri c;

    public bs6(mkc mkcVar, Uri uri, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                mkcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mkcVar.a(uri);
                return;
        }
    }
}
