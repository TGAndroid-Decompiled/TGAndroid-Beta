package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class kr6 implements Runnable {
    public final byte a;
    public final yjf b;
    public final Uri c;

    public kr6(yjf yjfVar, Uri uri, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                yjfVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                yjfVar.a(uri);
                return;
        }
    }
}
