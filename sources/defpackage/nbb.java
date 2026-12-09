package defpackage;

import org.telegram.messenger.MediaController;
public final class nbb implements Runnable {
    public final byte a;
    public final wbb b;

    public nbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                vvb vvbVar = wbbVar.T;
                if (vvbVar != null) {
                    wbbVar.T = null;
                    wbbVar.removeView(vvbVar);
                    return;
                }
                return;
            default:
                ubb ubbVar = wbbVar.a0;
                if (ubbVar != null) {
                    if (ubbVar.r != null) {
                        MediaController.z().d(wbbVar.a0.r);
                        hf4.H(wbbVar.a).b(wbbVar.a0.b, false);
                        wbbVar.a0.getClass();
                    }
                    wbbVar.a0.a();
                    wbbVar.a0 = null;
                }
                wbbVar.e0.a();
                wbbVar.e0 = null;
                return;
        }
    }
}
