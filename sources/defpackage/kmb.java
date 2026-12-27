package defpackage;

import org.telegram.messenger.MediaController;
public final class kmb implements Runnable {
    public final byte a;
    public final umb b;

    public kmb(umb umbVar, byte b) {
        this.a = b;
        this.b = umbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        umb umbVar = this.b;
        switch (b) {
            case 0:
                xqd xqdVar = umbVar.W;
                if (xqdVar != null) {
                    umbVar.W = null;
                    umbVar.removeView(xqdVar);
                    return;
                }
                return;
            default:
                smb smbVar = umbVar.d0;
                if (smbVar != null) {
                    if (smbVar.r != null) {
                        MediaController.x().c(umbVar.d0.r);
                        hk4.I(umbVar.a).b(umbVar.d0.b, false);
                        umbVar.d0.getClass();
                    }
                    umbVar.d0.a();
                    umbVar.d0 = null;
                }
                umbVar.h0.a();
                umbVar.h0 = null;
                return;
        }
    }
}
