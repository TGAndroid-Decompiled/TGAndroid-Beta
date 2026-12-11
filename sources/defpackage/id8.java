package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class id8 implements Runnable {
    public final byte a;
    public final ukb b;

    public id8(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ukbVar.U();
                return;
            case 1:
                ukbVar.d0 = true;
                ukbVar.k(true);
                return;
            case 2:
                if (ukbVar.G != null) {
                    jkb jkbVar = ukbVar.w;
                    if (jkbVar != null) {
                        eo5.c = true;
                        jkbVar.setLayerType(2, null);
                    }
                    ukbVar.G.addListener(new dkb(ukbVar, (byte) 0));
                    ukbVar.G.setDuration(320L);
                    ukbVar.G.setInterpolator(r63.h);
                    ukbVar.G.start();
                    return;
                }
                return;
            case 3:
                ukbVar.w0 = null;
                ukbVar.U();
                return;
            case 4:
                ukbVar.P(true);
                return;
            case 5:
                ukbVar.W();
                rkb rkbVar = ukbVar.t0;
                ImageReceiver imageReceiver = rkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = rkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                ukbVar.h();
                return;
        }
    }
}
