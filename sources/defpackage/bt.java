package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class bt implements Runnable {
    public final byte a;
    public final float b;
    public final kr7 c;
    public final Object d;

    public bt(kr7 kr7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) kr7Var;
                hx5 hx5Var = (hx5) obj;
                oVar.i0.N.c(true, 0.0f);
                hx5Var.p = new gt(oVar, f, (byte) 0);
                hx5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) kr7Var;
                z77 z77Var = (z77) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(z77Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
