package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ne8 implements Runnable {
    public final byte a;
    public final nmb b;

    public ne8(nmb nmbVar, byte b) {
        this.a = b;
        this.b = nmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nmb nmbVar = this.b;
        switch (b) {
            case 0:
                nmbVar.U();
                return;
            case 1:
                nmbVar.d0 = true;
                nmbVar.k(true);
                return;
            case 2:
                if (nmbVar.G != null) {
                    cmb cmbVar = nmbVar.w;
                    if (cmbVar != null) {
                        bp5.c = true;
                        cmbVar.setLayerType(2, null);
                    }
                    nmbVar.G.addListener(new wlb(nmbVar, (byte) 0));
                    nmbVar.G.setDuration(320L);
                    nmbVar.G.setInterpolator(f73.h);
                    nmbVar.G.start();
                    return;
                }
                return;
            case 3:
                nmbVar.w0 = null;
                nmbVar.U();
                return;
            case 4:
                nmbVar.P(true);
                return;
            case 5:
                nmbVar.W();
                kmb kmbVar = nmbVar.t0;
                ImageReceiver imageReceiver = kmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = kmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                nmbVar.i();
                return;
        }
    }
}
