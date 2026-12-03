package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class ir6 implements Runnable {
    public final byte a;
    public final pic b;
    public final Uri c;

    public ir6(pic picVar, Uri uri, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                picVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                picVar.a(uri);
                return;
        }
    }
}
