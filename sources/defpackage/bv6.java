package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class bv6 implements Runnable {
    public final byte a;
    public final cqc b;
    public final Uri c;

    public bv6(cqc cqcVar, Uri uri, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                cqcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                cqcVar.a(uri);
                return;
        }
    }
}
