package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class cv implements Runnable {
    public final byte a;
    public final float b;
    public final a38 c;
    public final Object d;

    public cv(a38 a38Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = a38Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) a38Var;
                y66 y66Var = (y66) obj;
                oVar.l0.Q.c(true, 0.0f);
                y66Var.p = new gv(oVar, f, (byte) 0);
                y66Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) a38Var;
                vh7 vh7Var = (vh7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(vh7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    return;
                }
                return;
        }
    }
}
