package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class bu implements Runnable {
    public final byte a;
    public final float b;
    public final zu7 c;
    public final Object d;

    public bu(zu7 zu7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) zu7Var;
                wz5 wz5Var = (wz5) obj;
                oVar.i0.N.c(true, 0.0f);
                wz5Var.p = new fu(oVar, f, (byte) 0);
                wz5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) zu7Var;
                pa7 pa7Var = (pa7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(pa7Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
