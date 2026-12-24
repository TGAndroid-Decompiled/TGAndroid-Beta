package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class fg8 implements Runnable {
    public final byte a;
    public final qob b;

    public fg8(qob qobVar, byte b) {
        this.a = b;
        this.b = qobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qob qobVar = this.b;
        switch (b) {
            case 0:
                qobVar.U();
                return;
            case 1:
                qobVar.d0 = true;
                qobVar.k(true);
                return;
            case 2:
                if (qobVar.G != null) {
                    fob fobVar = qobVar.w;
                    if (fobVar != null) {
                        pp5.c = true;
                        fobVar.setLayerType(2, null);
                    }
                    qobVar.G.addListener(new znb(qobVar, (byte) 0));
                    qobVar.G.setDuration(320L);
                    qobVar.G.setInterpolator(a73.h);
                    qobVar.G.start();
                    return;
                }
                return;
            case 3:
                qobVar.w0 = null;
                qobVar.U();
                return;
            case 4:
                qobVar.P(true);
                return;
            case 5:
                qobVar.W();
                nob nobVar = qobVar.t0;
                ImageReceiver imageReceiver = nobVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = nobVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    return;
                }
                return;
            default:
                qobVar.h();
                return;
        }
    }
}
