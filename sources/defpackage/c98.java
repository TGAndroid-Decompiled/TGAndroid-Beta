package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class c98 implements Runnable {
    public final byte a;
    public final jgb b;

    public c98(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.U();
                return;
            case 1:
                jgbVar.d0 = true;
                jgbVar.k(true);
                return;
            case 2:
                if (jgbVar.G != null) {
                    yfb yfbVar = jgbVar.w;
                    if (yfbVar != null) {
                        vk5.c = true;
                        yfbVar.setLayerType(2, null);
                    }
                    jgbVar.G.addListener(new sfb(jgbVar, (byte) 0));
                    jgbVar.G.setDuration(320L);
                    jgbVar.G.setInterpolator(v43.h);
                    jgbVar.G.start();
                    return;
                }
                return;
            case 3:
                jgbVar.w0 = null;
                jgbVar.U();
                return;
            case 4:
                jgbVar.P(true);
                return;
            case 5:
                jgbVar.W();
                ggb ggbVar = jgbVar.t0;
                ImageReceiver imageReceiver = ggbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = ggbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                jgbVar.h();
                return;
        }
    }
}
