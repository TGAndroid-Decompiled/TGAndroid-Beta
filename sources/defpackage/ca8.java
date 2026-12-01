package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ca8 implements Runnable {
    public final byte a;
    public final khb b;

    public ca8(khb khbVar, byte b) {
        this.a = b;
        this.b = khbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        khb khbVar = this.b;
        switch (b) {
            case 0:
                khbVar.U();
                return;
            case 1:
                khbVar.d0 = true;
                khbVar.k(true);
                return;
            case 2:
                if (khbVar.G != null) {
                    zgb zgbVar = khbVar.w;
                    if (zgbVar != null) {
                        sl5.c = true;
                        zgbVar.setLayerType(2, null);
                    }
                    khbVar.G.addListener(new tgb(khbVar, (byte) 0));
                    khbVar.G.setDuration(320L);
                    khbVar.G.setInterpolator(q53.h);
                    khbVar.G.start();
                    return;
                }
                return;
            case 3:
                khbVar.w0 = null;
                khbVar.U();
                return;
            case 4:
                khbVar.P(true);
                return;
            case 5:
                khbVar.W();
                hhb hhbVar = khbVar.t0;
                ImageReceiver imageReceiver = hhbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = hhbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                khbVar.h();
                return;
        }
    }
}
