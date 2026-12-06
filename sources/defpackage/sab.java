package defpackage;

import org.telegram.messenger.MediaController;
public final class sab implements Runnable {
    public final byte a;
    public final bbb b;

    public sab(bbb bbbVar, byte b) {
        this.a = b;
        this.b = bbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bbb bbbVar = this.b;
        switch (b) {
            case 0:
                avb avbVar = bbbVar.T;
                if (avbVar != null) {
                    bbbVar.T = null;
                    bbbVar.removeView(avbVar);
                    return;
                }
                return;
            default:
                zab zabVar = bbbVar.a0;
                if (zabVar != null) {
                    if (zabVar.r != null) {
                        MediaController.z().d(bbbVar.a0.r);
                        df4.H(bbbVar.a).b(bbbVar.a0.b, false);
                        bbbVar.a0.getClass();
                    }
                    bbbVar.a0.a();
                    bbbVar.a0 = null;
                }
                bbbVar.e0.a();
                bbbVar.e0 = null;
                return;
        }
    }
}
