package defpackage;

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class gt6 implements Runnable {
    public final byte a;
    public final glc b;
    public final Uri c;

    public gt6(glc glcVar, Uri uri, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                glcVar.a(uri);
                return;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                glcVar.a(uri);
                return;
        }
    }
}
