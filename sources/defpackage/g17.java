package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class g17 implements Runnable {
    public final byte a;
    public final kyc b;
    public final Uri c;

    public g17(kyc kycVar, Uri uri, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                kycVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                kycVar.a(uri);
                return;
        }
    }
}
