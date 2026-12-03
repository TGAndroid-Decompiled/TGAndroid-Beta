package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class va8 implements Runnable {
    public final byte a;
    public final gib b;

    public va8(gib gibVar, byte b) {
        this.a = b;
        this.b = gibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gib gibVar = this.b;
        switch (b) {
            case 0:
                gibVar.U();
                return;
            case 1:
                gibVar.d0 = true;
                gibVar.k(true);
                return;
            case 2:
                if (gibVar.G != null) {
                    vhb vhbVar = gibVar.w;
                    if (vhbVar != null) {
                        mm5.c = true;
                        vhbVar.setLayerType(2, null);
                    }
                    gibVar.G.addListener(new phb(gibVar, (byte) 0));
                    gibVar.G.setDuration(320L);
                    gibVar.G.setInterpolator(j63.h);
                    gibVar.G.start();
                    return;
                }
                return;
            case 3:
                gibVar.w0 = null;
                gibVar.U();
                return;
            case 4:
                gibVar.P(true);
                return;
            case 5:
                gibVar.W();
                dib dibVar = gibVar.t0;
                ImageReceiver imageReceiver = dibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = dibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                gibVar.h();
                return;
        }
    }
}
