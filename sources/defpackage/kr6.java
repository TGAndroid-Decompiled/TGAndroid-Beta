package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class kr6 implements Runnable {
    public final byte a;
    public final qic b;
    public final Uri c;

    public kr6(qic qicVar, Uri uri, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                qicVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                qicVar.a(uri);
                return;
        }
    }
}
