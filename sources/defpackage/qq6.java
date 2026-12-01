package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class qq6 implements Runnable {
    public final byte a;
    public final shc b;
    public final Uri c;

    public qq6(shc shcVar, Uri uri, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                shcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                shcVar.a(uri);
                return;
        }
    }
}
