package defpackage;

import android.net.Uri;
public final class fl implements Runnable {
    public final byte a;
    public final hl b;

    public fl(hl hlVar, byte b) {
        this.a = b;
        this.b = hlVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hl hlVar = this.b;
        switch (b) {
            case 0:
                hlVar.a.unregisterReceiver(hlVar.d);
                return;
            case 1:
                hlVar.a();
                return;
            default:
                Uri uri = hl.g;
                hlVar.b();
                return;
        }
    }
}
