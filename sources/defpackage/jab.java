package defpackage;

import org.telegram.messenger.MediaController;
public final class jab implements Runnable {
    public final byte a;
    public final sab b;

    public jab(sab sabVar, byte b) {
        this.a = b;
        this.b = sabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sab sabVar = this.b;
        switch (b) {
            case 0:
                tub tubVar = sabVar.T;
                if (tubVar != null) {
                    sabVar.T = null;
                    sabVar.removeView(tubVar);
                    return;
                }
                return;
            default:
                qab qabVar = sabVar.a0;
                if (qabVar != null) {
                    if (qabVar.r != null) {
                        MediaController.z().d(sabVar.a0.r);
                        ze4.H(sabVar.a).b(sabVar.a0.b, false);
                        sabVar.a0.getClass();
                    }
                    sabVar.a0.a();
                    sabVar.a0 = null;
                }
                sabVar.e0.a();
                sabVar.e0 = null;
                return;
        }
    }
}
