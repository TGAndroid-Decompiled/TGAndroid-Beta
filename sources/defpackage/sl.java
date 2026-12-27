package defpackage;

import android.net.Uri;
public final class sl implements Runnable {
    public final byte a;
    public final ul b;

    public sl(ul ulVar, byte b) {
        this.a = b;
        this.b = ulVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ul ulVar = this.b;
        switch (b) {
            case 0:
                ulVar.a.unregisterReceiver(ulVar.d);
                return;
            case 1:
                ulVar.a();
                return;
            default:
                Uri uri = ul.g;
                ulVar.b();
                return;
        }
    }
}
