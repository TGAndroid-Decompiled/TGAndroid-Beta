package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class le8 implements Runnable {
    public final byte a;
    public final qkb b;

    public le8(qkb qkbVar, byte b) {
        this.a = b;
        this.b = qkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkb qkbVar = this.b;
        switch (b) {
            case 0:
                qkbVar.U();
                return;
            case 1:
                qkbVar.g0 = true;
                qkbVar.k(true);
                return;
            case 2:
                if (qkbVar.J != null) {
                    fkb fkbVar = qkbVar.w;
                    if (fkbVar != null) {
                        fp5.c = true;
                        fkbVar.setLayerType(2, null);
                    }
                    qkbVar.J.addListener(new zjb(qkbVar, (byte) 0));
                    qkbVar.J.setDuration(320L);
                    qkbVar.J.setInterpolator(h63.h);
                    qkbVar.J.start();
                    return;
                }
                return;
            case 3:
                qkbVar.z0 = null;
                qkbVar.U();
                return;
            case 4:
                qkbVar.P(true);
                return;
            case 5:
                qkbVar.W();
                nkb nkbVar = qkbVar.w0;
                ImageReceiver imageReceiver = nkbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = nkbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    return;
                }
                return;
            default:
                qkbVar.j();
                return;
        }
    }
}
