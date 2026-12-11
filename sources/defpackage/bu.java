package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class bu implements Runnable {
    public final byte a;
    public final float b;
    public final nu7 c;
    public final Object d;

    public bu(nu7 nu7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nu7Var;
                uz5 uz5Var = (uz5) obj;
                oVar.i0.N.c(true, 0.0f);
                uz5Var.p = new fu(oVar, f, (byte) 0);
                uz5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) nu7Var;
                ca7 ca7Var = (ca7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.L(ca7Var)) {
                        mediaController.g0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
