package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class fa8 implements Runnable {
    public final byte a;
    public final nhb b;

    public fa8(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.U();
                return;
            case 1:
                nhbVar.d0 = true;
                nhbVar.k(true);
                return;
            case 2:
                if (nhbVar.G != null) {
                    chb chbVar = nhbVar.w;
                    if (chbVar != null) {
                        tl5.c = true;
                        chbVar.setLayerType(2, null);
                    }
                    nhbVar.G.addListener(new wgb(nhbVar, (byte) 0));
                    nhbVar.G.setDuration(320L);
                    nhbVar.G.setInterpolator(q53.h);
                    nhbVar.G.start();
                    return;
                }
                return;
            case 3:
                nhbVar.w0 = null;
                nhbVar.U();
                return;
            case 4:
                nhbVar.P(true);
                return;
            case 5:
                nhbVar.W();
                khb khbVar = nhbVar.t0;
                ImageReceiver imageReceiver = khbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = khbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                nhbVar.h();
                return;
        }
    }
}
