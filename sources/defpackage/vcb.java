package defpackage;

import org.telegram.messenger.MediaController;
public final class vcb implements Runnable {
    public final byte a;
    public final fdb b;

    public vcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                hle hleVar = fdbVar.W;
                if (hleVar != null) {
                    fdbVar.W = null;
                    fdbVar.removeView(hleVar);
                    return;
                }
                return;
            default:
                ddb ddbVar = fdbVar.d0;
                if (ddbVar != null) {
                    if (ddbVar.r != null) {
                        MediaController.x().c(fdbVar.d0.r);
                        pg4.I(fdbVar.a).b(fdbVar.d0.b, false);
                        fdbVar.d0.getClass();
                    }
                    fdbVar.d0.a();
                    fdbVar.d0 = null;
                }
                fdbVar.h0.a();
                fdbVar.h0 = null;
                return;
        }
    }
}
