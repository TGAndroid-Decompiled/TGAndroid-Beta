package defpackage;

import org.telegram.messenger.MediaController;
public final class rmb implements Runnable {
    public final byte a;
    public final bnb b;

    public rmb(bnb bnbVar, byte b) {
        this.a = b;
        this.b = bnbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bnb bnbVar = this.b;
        switch (b) {
            case 0:
                t7c t7cVar = bnbVar.W;
                if (t7cVar != null) {
                    bnbVar.W = null;
                    bnbVar.removeView(t7cVar);
                    return;
                }
                return;
            default:
                zmb zmbVar = bnbVar.d0;
                if (zmbVar != null) {
                    if (zmbVar.r != null) {
                        MediaController.x().c(bnbVar.d0.r);
                        ok4.I(bnbVar.a).b(bnbVar.d0.b, false);
                        bnbVar.d0.getClass();
                    }
                    bnbVar.d0.a();
                    bnbVar.d0 = null;
                }
                bnbVar.h0.a();
                bnbVar.h0 = null;
                return;
        }
    }
}
