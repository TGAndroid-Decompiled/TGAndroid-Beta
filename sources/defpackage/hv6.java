package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class hv6 implements Runnable {
    public final byte a;
    public final ubf b;
    public final Uri c;

    public hv6(ubf ubfVar, Uri uri, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ubfVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                ubfVar.a(uri);
                return;
        }
    }
}
