package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class rd8 implements Runnable {
    public final byte a;
    public final zkb b;

    public rd8(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.U();
                return;
            case 1:
                zkbVar.d0 = true;
                zkbVar.k(true);
                return;
            case 2:
                if (zkbVar.G != null) {
                    okb okbVar = zkbVar.w;
                    if (okbVar != null) {
                        fo5.c = true;
                        okbVar.setLayerType(2, null);
                    }
                    zkbVar.G.addListener(new ikb(zkbVar, (byte) 0));
                    zkbVar.G.setDuration(320L);
                    zkbVar.G.setInterpolator(t63.h);
                    zkbVar.G.start();
                    return;
                }
                return;
            case 3:
                zkbVar.w0 = null;
                zkbVar.U();
                return;
            case 4:
                zkbVar.P(true);
                return;
            case 5:
                zkbVar.W();
                wkb wkbVar = zkbVar.t0;
                ImageReceiver imageReceiver = wkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = wkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                zkbVar.h();
                return;
        }
    }
}
