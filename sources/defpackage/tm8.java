package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class tm8 implements Runnable {
    public final byte a;
    public final lwb b;

    public tm8(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lwb lwbVar = this.b;
        switch (b) {
            case 0:
                lwbVar.U();
                return;
            case 1:
                lwbVar.g0 = true;
                lwbVar.k(true);
                return;
            case 2:
                if (lwbVar.J != null) {
                    awb awbVar = lwbVar.w;
                    if (awbVar != null) {
                        dv5.c = true;
                        awbVar.setLayerType(2, null);
                    }
                    lwbVar.J.addListener(new uvb(lwbVar, (byte) 0));
                    lwbVar.J.setDuration(320L);
                    lwbVar.J.setInterpolator(m93.h);
                    lwbVar.J.start();
                    return;
                }
                return;
            case 3:
                lwbVar.z0 = null;
                lwbVar.U();
                return;
            case 4:
                lwbVar.P(true);
                return;
            case 5:
                lwbVar.W();
                iwb iwbVar = lwbVar.w0;
                ImageReceiver imageReceiver = iwbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = iwbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    return;
                }
                return;
            default:
                lwbVar.i();
                return;
        }
    }
}
