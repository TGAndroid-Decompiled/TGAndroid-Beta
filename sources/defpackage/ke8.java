package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ke8 implements Runnable {
    public final byte a;
    public final gmb b;

    public ke8(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                gmbVar.U();
                return;
            case 1:
                gmbVar.d0 = true;
                gmbVar.k(true);
                return;
            case 2:
                if (gmbVar.G != null) {
                    vlb vlbVar = gmbVar.w;
                    if (vlbVar != null) {
                        zo5.c = true;
                        vlbVar.setLayerType(2, null);
                    }
                    gmbVar.G.addListener(new plb(gmbVar, (byte) 0));
                    gmbVar.G.setDuration(320L);
                    gmbVar.G.setInterpolator(f73.h);
                    gmbVar.G.start();
                    return;
                }
                return;
            case 3:
                gmbVar.w0 = null;
                gmbVar.U();
                return;
            case 4:
                gmbVar.P(true);
                return;
            case 5:
                gmbVar.W();
                dmb dmbVar = gmbVar.t0;
                ImageReceiver imageReceiver = dmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = dmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                gmbVar.i();
                return;
        }
    }
}
