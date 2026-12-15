package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class oe8 implements Runnable {
    public final byte a;
    public final qmb b;

    public oe8(qmb qmbVar, byte b) {
        this.a = b;
        this.b = qmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmb qmbVar = this.b;
        switch (b) {
            case 0:
                qmbVar.U();
                return;
            case 1:
                qmbVar.d0 = true;
                qmbVar.k(true);
                return;
            case 2:
                if (qmbVar.G != null) {
                    fmb fmbVar = qmbVar.w;
                    if (fmbVar != null) {
                        cp5.c = true;
                        fmbVar.setLayerType(2, null);
                    }
                    qmbVar.G.addListener(new zlb(qmbVar, (byte) 0));
                    qmbVar.G.setDuration(320L);
                    qmbVar.G.setInterpolator(f73.h);
                    qmbVar.G.start();
                    return;
                }
                return;
            case 3:
                qmbVar.w0 = null;
                qmbVar.U();
                return;
            case 4:
                qmbVar.P(true);
                return;
            case 5:
                qmbVar.W();
                nmb nmbVar = qmbVar.t0;
                ImageReceiver imageReceiver = nmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = nmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                qmbVar.i();
                return;
        }
    }
}
