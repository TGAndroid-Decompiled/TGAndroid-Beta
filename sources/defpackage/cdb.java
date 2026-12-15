package defpackage;

import org.telegram.messenger.MediaController;
public final class cdb implements Runnable {
    public final byte a;
    public final ldb b;

    public cdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                pxb pxbVar = ldbVar.T;
                if (pxbVar != null) {
                    ldbVar.T = null;
                    ldbVar.removeView(pxbVar);
                    return;
                }
                return;
            default:
                jdb jdbVar = ldbVar.a0;
                if (jdbVar != null) {
                    if (jdbVar.r != null) {
                        MediaController.y().c(ldbVar.a0.r);
                        xf4.H(ldbVar.a).b(ldbVar.a0.b, false);
                        ldbVar.a0.getClass();
                    }
                    ldbVar.a0.a();
                    ldbVar.a0 = null;
                }
                ldbVar.e0.a();
                ldbVar.e0 = null;
                return;
        }
    }
}
