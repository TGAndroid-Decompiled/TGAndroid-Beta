package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class qe8 implements Runnable {
    public final byte a;
    public final smb b;

    public qe8(smb smbVar, byte b) {
        this.a = b;
        this.b = smbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smb smbVar = this.b;
        switch (b) {
            case 0:
                smbVar.U();
                return;
            case 1:
                smbVar.d0 = true;
                smbVar.k(true);
                return;
            case 2:
                if (smbVar.G != null) {
                    hmb hmbVar = smbVar.w;
                    if (hmbVar != null) {
                        ep5.c = true;
                        hmbVar.setLayerType(2, null);
                    }
                    smbVar.G.addListener(new bmb(smbVar, (byte) 0));
                    smbVar.G.setDuration(320L);
                    smbVar.G.setInterpolator(f73.h);
                    smbVar.G.start();
                    return;
                }
                return;
            case 3:
                smbVar.w0 = null;
                smbVar.U();
                return;
            case 4:
                smbVar.P(true);
                return;
            case 5:
                smbVar.W();
                pmb pmbVar = smbVar.t0;
                ImageReceiver imageReceiver = pmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = pmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                smbVar.i();
                return;
        }
    }
}
