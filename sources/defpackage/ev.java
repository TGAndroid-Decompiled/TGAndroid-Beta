package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class ev implements Runnable {
    public final byte a;
    public final float b;
    public final f38 c;
    public final Object d;

    public ev(f38 f38Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) f38Var;
                g76 g76Var = (g76) obj;
                oVar.l0.Q.c(true, 0.0f);
                g76Var.p = new iv(oVar, f, (byte) 0);
                g76Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) f38Var;
                fi7 fi7Var = (fi7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(fi7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    return;
                }
                return;
        }
    }
}
