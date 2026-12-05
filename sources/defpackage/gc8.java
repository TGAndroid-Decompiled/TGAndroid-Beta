package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class gc8 implements Runnable {
    public final byte a;
    public final ujb b;

    public gc8(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.U();
                return;
            case 1:
                ujbVar.d0 = true;
                ujbVar.k(true);
                return;
            case 2:
                if (ujbVar.G != null) {
                    jjb jjbVar = ujbVar.w;
                    if (jjbVar != null) {
                        vm5.c = true;
                        jjbVar.setLayerType(2, null);
                    }
                    ujbVar.G.addListener(new djb(ujbVar, (byte) 0));
                    ujbVar.G.setDuration(320L);
                    ujbVar.G.setInterpolator(j63.h);
                    ujbVar.G.start();
                    return;
                }
                return;
            case 3:
                ujbVar.w0 = null;
                ujbVar.U();
                return;
            case 4:
                ujbVar.P(true);
                return;
            case 5:
                ujbVar.W();
                rjb rjbVar = ujbVar.t0;
                ImageReceiver imageReceiver = rjbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = rjbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                ujbVar.i();
                return;
        }
    }
}
