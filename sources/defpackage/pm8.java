package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pm8 implements Runnable {
    public final byte a;
    public final ewb b;

    public pm8(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewb ewbVar = this.b;
        switch (b) {
            case 0:
                ewbVar.U();
                return;
            case 1:
                ewbVar.g0 = true;
                ewbVar.k(true);
                return;
            case 2:
                if (ewbVar.J != null) {
                    tvb tvbVar = ewbVar.w;
                    if (tvbVar != null) {
                        uu5.c = true;
                        tvbVar.setLayerType(2, null);
                    }
                    ewbVar.J.addListener(new nvb(ewbVar, (byte) 0));
                    ewbVar.J.setDuration(320L);
                    ewbVar.J.setInterpolator(d93.h);
                    ewbVar.J.start();
                    return;
                }
                return;
            case 3:
                ewbVar.z0 = null;
                ewbVar.U();
                return;
            case 4:
                ewbVar.P(true);
                return;
            case 5:
                ewbVar.W();
                bwb bwbVar = ewbVar.w0;
                ImageReceiver imageReceiver = bwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = bwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    return;
                }
                return;
            default:
                ewbVar.i();
                return;
        }
    }
}
