package defpackage;

import android.net.Uri;
import org.telegram.messenger.MediaController;
public final class po6 implements Runnable {
    public final byte a;
    public final gfc b;
    public final Uri c;

    public po6(gfc gfcVar, Uri uri, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = uri;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                String[] strArr = MediaController.W1;
                gfcVar.a(uri);
                return;
            default:
                String[] strArr2 = MediaController.W1;
                gfcVar.a(uri);
                return;
        }
    }
}
