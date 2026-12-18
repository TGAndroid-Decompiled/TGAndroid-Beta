package defpackage;

import org.telegram.messenger.MediaController;
public final class ukb implements Runnable {
    public final byte a;
    public final dlb b;

    public ukb(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dlb dlbVar = this.b;
        switch (b) {
            case 0:
                r5c r5cVar = dlbVar.W;
                if (r5cVar != null) {
                    dlbVar.W = null;
                    dlbVar.removeView(r5cVar);
                    return;
                }
                return;
            default:
                blb blbVar = dlbVar.d0;
                if (blbVar != null) {
                    if (blbVar.r != null) {
                        MediaController.x().c(dlbVar.d0.r);
                        kj4.H(dlbVar.a).b(dlbVar.d0.b, false);
                        dlbVar.d0.getClass();
                    }
                    dlbVar.d0.a();
                    dlbVar.d0 = null;
                }
                dlbVar.h0.a();
                dlbVar.h0 = null;
                return;
        }
    }
}
