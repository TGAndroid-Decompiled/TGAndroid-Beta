package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class dt6 implements Runnable {
    public final byte a;
    public final xkc b;
    public final Uri c;

    public dt6(xkc xkcVar, Uri uri, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                xkcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                xkcVar.a(uri);
                return;
        }
    }
}
