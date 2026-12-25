package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class r07 implements Runnable {
    public final byte a;
    public final cxc b;
    public final Uri c;

    public r07(cxc cxcVar, Uri uri, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cxcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                cxcVar.a(uri);
                return;
        }
    }
}
