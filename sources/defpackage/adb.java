package defpackage;

import org.telegram.messenger.MediaController;
public final class adb implements Runnable {
    public final byte a;
    public final jdb b;

    public adb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                nxb nxbVar = jdbVar.T;
                if (nxbVar != null) {
                    jdbVar.T = null;
                    jdbVar.removeView(nxbVar);
                    return;
                }
                return;
            default:
                hdb hdbVar = jdbVar.a0;
                if (hdbVar != null) {
                    if (hdbVar.r != null) {
                        MediaController.y().c(jdbVar.a0.r);
                        xf4.H(jdbVar.a).b(jdbVar.a0.b, false);
                        jdbVar.a0.getClass();
                    }
                    jdbVar.a0.a();
                    jdbVar.a0 = null;
                }
                jdbVar.e0.a();
                jdbVar.e0 = null;
                return;
        }
    }
}
