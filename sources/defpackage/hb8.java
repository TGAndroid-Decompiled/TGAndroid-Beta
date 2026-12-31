package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class hb8 implements Runnable {
    public final byte a;
    public final efb b;

    public hb8(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                efbVar.U();
                return;
            case 1:
                efbVar.g0 = true;
                efbVar.k(true);
                return;
            case 2:
                if (efbVar.J != null) {
                    ueb uebVar = efbVar.w;
                    if (uebVar != null) {
                        dm5.c = true;
                        uebVar.setLayerType(2, null);
                    }
                    efbVar.J.addListener(new peb(efbVar, (byte) 0));
                    efbVar.J.setDuration(320L);
                    efbVar.J.setInterpolator(t43.h);
                    efbVar.J.start();
                    return;
                }
                return;
            case 3:
                efbVar.z0 = null;
                efbVar.U();
                return;
            case 4:
                efbVar.P(true);
                return;
            case 5:
                efbVar.W();
                bfb bfbVar = efbVar.w0;
                ImageReceiver imageReceiver = bfbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = bfbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    return;
                }
                return;
            default:
                efbVar.i();
                return;
        }
    }
}
