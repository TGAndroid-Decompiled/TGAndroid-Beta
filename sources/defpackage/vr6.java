package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class vr6 implements Runnable {
    public final byte a;
    public final fkc b;
    public final Uri c;

    public vr6(fkc fkcVar, Uri uri, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                fkcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                fkcVar.a(uri);
                return;
        }
    }
}
