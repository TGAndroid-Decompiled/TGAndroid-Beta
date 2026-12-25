package defpackage;

import org.telegram.messenger.MediaController;
public final class slb implements Runnable {
    public final byte a;
    public final cmb b;

    public slb(cmb cmbVar, byte b) {
        this.a = b;
        this.b = cmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cmb cmbVar = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = cmbVar.W;
                if (m6cVar != null) {
                    cmbVar.W = null;
                    cmbVar.removeView(m6cVar);
                    return;
                }
                return;
            default:
                amb ambVar = cmbVar.d0;
                if (ambVar != null) {
                    if (ambVar.r != null) {
                        MediaController.x().c(cmbVar.d0.r);
                        mk4.I(cmbVar.a).b(cmbVar.d0.b, false);
                        cmbVar.d0.getClass();
                    }
                    cmbVar.d0.a();
                    cmbVar.d0 = null;
                }
                cmbVar.h0.a();
                cmbVar.h0 = null;
                return;
        }
    }
}
