package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class g88 implements Runnable {
    public final byte a;
    public final lfb b;

    public g88(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                lfbVar.U();
                return;
            case 1:
                lfbVar.d0 = true;
                lfbVar.k(true);
                return;
            case 2:
                if (lfbVar.G != null) {
                    afb afbVar = lfbVar.w;
                    if (afbVar != null) {
                        mk5.c = true;
                        afbVar.setLayerType(2, null);
                    }
                    lfbVar.G.addListener(new ueb(lfbVar, (byte) 0));
                    lfbVar.G.setDuration(320L);
                    lfbVar.G.setInterpolator(r53.h);
                    lfbVar.G.start();
                    return;
                }
                return;
            case 3:
                lfbVar.w0 = null;
                lfbVar.U();
                return;
            case 4:
                lfbVar.P(true);
                return;
            case 5:
                lfbVar.W();
                ifb ifbVar = lfbVar.t0;
                ImageReceiver imageReceiver = ifbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = ifbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                lfbVar.h();
                return;
        }
    }
}
