package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class ct implements Runnable {
    public final byte a;
    public final float b;
    public final hq7 c;
    public final Object d;

    public ct(hq7 hq7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) hq7Var;
                jw5 jw5Var = (jw5) obj;
                oVar.i0.N.c(true, 0.0f);
                jw5Var.p = new ht(oVar, f, (byte) 0);
                jw5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) hq7Var;
                a77 a77Var = (a77) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(a77Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
