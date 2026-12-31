package defpackage;

import org.telegram.messenger.MediaController;
public final class u5b implements Runnable {
    public final byte a;
    public final e6b b;

    public u5b(e6b e6bVar, byte b) {
        this.a = b;
        this.b = e6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e6b e6bVar = this.b;
        switch (b) {
            case 0:
                jue jueVar = e6bVar.W;
                if (jueVar != null) {
                    e6bVar.W = null;
                    e6bVar.removeView(jueVar);
                    return;
                }
                return;
            default:
                c6b c6bVar = e6bVar.d0;
                if (c6bVar != null) {
                    if (c6bVar.r != null) {
                        MediaController.x().c(e6bVar.d0.r);
                        le4.I(e6bVar.a).b(e6bVar.d0.b, false);
                        e6bVar.d0.getClass();
                    }
                    e6bVar.d0.a();
                    e6bVar.d0 = null;
                }
                e6bVar.h0.a();
                e6bVar.h0 = null;
                return;
        }
    }
}
