package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class dg8 implements Runnable {
    public final byte a;
    public final lmb b;

    public dg8(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.U();
                return;
            case 1:
                lmbVar.g0 = true;
                lmbVar.k(true);
                return;
            case 2:
                if (lmbVar.J != null) {
                    amb ambVar = lmbVar.w;
                    if (ambVar != null) {
                        hp5.c = true;
                        ambVar.setLayerType(2, null);
                    }
                    lmbVar.J.addListener(new ulb(lmbVar, (byte) 0));
                    lmbVar.J.setDuration(320L);
                    lmbVar.J.setInterpolator(i63.h);
                    lmbVar.J.start();
                    return;
                }
                return;
            case 3:
                lmbVar.z0 = null;
                lmbVar.U();
                return;
            case 4:
                lmbVar.P(true);
                return;
            case 5:
                lmbVar.W();
                imb imbVar = lmbVar.w0;
                ImageReceiver imageReceiver = imbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = imbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    return;
                }
                return;
            default:
                lmbVar.j();
                return;
        }
    }
}
