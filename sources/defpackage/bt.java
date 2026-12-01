package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class bt implements Runnable {
    public final byte a;
    public final float b;
    public final jr7 c;
    public final Object d;

    public bt(jr7 jr7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) jr7Var;
                ix5 ix5Var = (ix5) obj;
                oVar.i0.N.c(true, 0.0f);
                ix5Var.p = new gt(oVar, f, (byte) 0);
                ix5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) jr7Var;
                a87 a87Var = (a87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(a87Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
