package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class nc8 implements Runnable {
    public final byte a;
    public final dkb b;

    public nc8(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                dkbVar.U();
                return;
            case 1:
                dkbVar.d0 = true;
                dkbVar.k(true);
                return;
            case 2:
                if (dkbVar.G != null) {
                    sjb sjbVar = dkbVar.w;
                    if (sjbVar != null) {
                        bn5.c = true;
                        sjbVar.setLayerType(2, null);
                    }
                    dkbVar.G.addListener(new mjb(dkbVar, (byte) 0));
                    dkbVar.G.setDuration(320L);
                    dkbVar.G.setInterpolator(n63.h);
                    dkbVar.G.start();
                    return;
                }
                return;
            case 3:
                dkbVar.w0 = null;
                dkbVar.U();
                return;
            case 4:
                dkbVar.P(true);
                return;
            case 5:
                dkbVar.W();
                akb akbVar = dkbVar.t0;
                ImageReceiver imageReceiver = akbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = akbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                dkbVar.h();
                return;
        }
    }
}
