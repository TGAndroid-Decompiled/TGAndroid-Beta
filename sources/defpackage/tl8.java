package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class tl8 implements Runnable {
    public final byte a;
    public final nvb b;

    public tl8(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                nvbVar.U();
                return;
            case 1:
                nvbVar.g0 = true;
                nvbVar.k(true);
                return;
            case 2:
                if (nvbVar.J != null) {
                    cvb cvbVar = nvbVar.w;
                    if (cvbVar != null) {
                        zu5.c = true;
                        cvbVar.setLayerType(2, null);
                    }
                    nvbVar.J.addListener(new wub(nvbVar, (byte) 0));
                    nvbVar.J.setDuration(320L);
                    nvbVar.J.setInterpolator(k93.h);
                    nvbVar.J.start();
                    return;
                }
                return;
            case 3:
                nvbVar.z0 = null;
                nvbVar.U();
                return;
            case 4:
                nvbVar.P(true);
                return;
            case 5:
                nvbVar.W();
                kvb kvbVar = nvbVar.w0;
                ImageReceiver imageReceiver = kvbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = kvbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    return;
                }
                return;
            default:
                nvbVar.i();
                return;
        }
    }
}
