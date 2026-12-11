package defpackage;

import org.telegram.messenger.MediaController;
public final class jbb implements Runnable {
    public final byte a;
    public final sbb b;

    public jbb(sbb sbbVar, byte b) {
        this.a = b;
        this.b = sbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sbb sbbVar = this.b;
        switch (b) {
            case 0:
                rvb rvbVar = sbbVar.T;
                if (rvbVar != null) {
                    sbbVar.T = null;
                    sbbVar.removeView(rvbVar);
                    return;
                }
                return;
            default:
                qbb qbbVar = sbbVar.a0;
                if (qbbVar != null) {
                    if (qbbVar.r != null) {
                        MediaController.y().c(sbbVar.a0.r);
                        gf4.H(sbbVar.a).b(sbbVar.a0.b, false);
                        sbbVar.a0.getClass();
                    }
                    sbbVar.a0.a();
                    sbbVar.a0 = null;
                }
                sbbVar.e0.a();
                sbbVar.e0 = null;
                return;
        }
    }
}
