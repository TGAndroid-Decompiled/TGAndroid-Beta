package defpackage;

import org.telegram.messenger.MediaController;
public final class r5b implements Runnable {
    public final byte a;
    public final a6b b;

    public r5b(a6b a6bVar, byte b) {
        this.a = b;
        this.b = a6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a6b a6bVar = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = a6bVar.T;
                if (xpbVar != null) {
                    a6bVar.T = null;
                    a6bVar.removeView(xpbVar);
                    return;
                }
                return;
            default:
                y5b y5bVar = a6bVar.a0;
                if (y5bVar != null) {
                    if (y5bVar.r != null) {
                        MediaController.z().d(a6bVar.a0.r);
                        tc4.H(a6bVar.a).b(a6bVar.a0.b, false);
                        a6bVar.a0.getClass();
                    }
                    a6bVar.a0.a();
                    a6bVar.a0 = null;
                }
                a6bVar.e0.a();
                a6bVar.e0 = null;
                return;
        }
    }
}
