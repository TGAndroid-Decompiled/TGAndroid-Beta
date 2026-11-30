package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class v78 implements Runnable {
    public final byte a;
    public final cfb b;

    public v78(cfb cfbVar, byte b) {
        this.a = b;
        this.b = cfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                cfbVar.U();
                return;
            case 1:
                cfbVar.d0 = true;
                cfbVar.k(true);
                return;
            case 2:
                if (cfbVar.G != null) {
                    reb rebVar = cfbVar.w;
                    if (rebVar != null) {
                        rj5.c = true;
                        rebVar.setLayerType(2, null);
                    }
                    cfbVar.G.addListener(new leb(cfbVar, (byte) 0));
                    cfbVar.G.setDuration(320L);
                    cfbVar.G.setInterpolator(t43.h);
                    cfbVar.G.start();
                    return;
                }
                return;
            case 3:
                cfbVar.w0 = null;
                cfbVar.U();
                return;
            case 4:
                cfbVar.P(true);
                return;
            case 5:
                cfbVar.W();
                zeb zebVar = cfbVar.t0;
                ImageReceiver imageReceiver = zebVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = zebVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                cfbVar.i();
                return;
        }
    }
}
