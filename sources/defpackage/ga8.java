package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ga8 implements Runnable {
    public final byte a;
    public final ohb b;

    public ga8(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.U();
                return;
            case 1:
                ohbVar.d0 = true;
                ohbVar.k(true);
                return;
            case 2:
                if (ohbVar.G != null) {
                    dhb dhbVar = ohbVar.w;
                    if (dhbVar != null) {
                        sl5.c = true;
                        dhbVar.setLayerType(2, null);
                    }
                    ohbVar.G.addListener(new xgb(ohbVar, (byte) 0));
                    ohbVar.G.setDuration(320L);
                    ohbVar.G.setInterpolator(q53.h);
                    ohbVar.G.start();
                    return;
                }
                return;
            case 3:
                ohbVar.w0 = null;
                ohbVar.U();
                return;
            case 4:
                ohbVar.P(true);
                return;
            case 5:
                ohbVar.W();
                lhb lhbVar = ohbVar.t0;
                ImageReceiver imageReceiver = lhbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = lhbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                ohbVar.h();
                return;
        }
    }
}
