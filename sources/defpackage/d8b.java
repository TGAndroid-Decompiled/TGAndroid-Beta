package defpackage;

import org.telegram.messenger.MediaController;
public final class d8b implements Runnable {
    public final byte a;
    public final m8b b;

    public d8b(m8b m8bVar, byte b) {
        this.a = b;
        this.b = m8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m8b m8bVar = this.b;
        switch (b) {
            case 0:
                msb msbVar = m8bVar.T;
                if (msbVar != null) {
                    m8bVar.T = null;
                    m8bVar.removeView(msbVar);
                    return;
                }
                return;
            default:
                k8b k8bVar = m8bVar.a0;
                if (k8bVar != null) {
                    if (k8bVar.r != null) {
                        MediaController.z().d(m8bVar.a0.r);
                        ud4.H(m8bVar.a).b(m8bVar.a0.b, false);
                        m8bVar.a0.getClass();
                    }
                    m8bVar.a0.a();
                    m8bVar.a0 = null;
                }
                m8bVar.e0.a();
                m8bVar.e0 = null;
                return;
        }
    }
}
