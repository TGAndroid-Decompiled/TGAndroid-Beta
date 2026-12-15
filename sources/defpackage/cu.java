package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class cu implements Runnable {
    public final byte a;
    public final float b;
    public final nv7 c;
    public final Object d;

    public cu(nv7 nv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nv7Var;
                s06 s06Var = (s06) obj;
                oVar.i0.N.c(true, 0.0f);
                s06Var.p = new gu(oVar, f, (byte) 0);
                s06Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) nv7Var;
                ab7 ab7Var = (ab7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(ab7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
