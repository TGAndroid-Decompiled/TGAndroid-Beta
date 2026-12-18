package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class hl8 implements Runnable {
    public final byte a;
    public final kub b;

    public hl8(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kub kubVar = this.b;
        switch (b) {
            case 0:
                kubVar.U();
                return;
            case 1:
                kubVar.g0 = true;
                kubVar.k(true);
                return;
            case 2:
                if (kubVar.J != null) {
                    ztb ztbVar = kubVar.w;
                    if (ztbVar != null) {
                        wt5.c = true;
                        ztbVar.setLayerType(2, null);
                    }
                    kubVar.J.addListener(new ttb(kubVar, (byte) 0));
                    kubVar.J.setDuration(320L);
                    kubVar.J.setInterpolator(i83.h);
                    kubVar.J.start();
                    return;
                }
                return;
            case 3:
                kubVar.z0 = null;
                kubVar.U();
                return;
            case 4:
                kubVar.P(true);
                return;
            case 5:
                kubVar.W();
                hub hubVar = kubVar.w0;
                ImageReceiver imageReceiver = hubVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(false, true);
                }
                ImageReceiver imageReceiver2 = hubVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.u0(false, true);
                    return;
                }
                return;
            default:
                kubVar.i();
                return;
        }
    }
}
