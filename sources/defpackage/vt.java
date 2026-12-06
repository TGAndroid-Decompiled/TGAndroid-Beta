package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class vt implements Runnable {
    public final byte a;
    public final float b;
    public final ut7 c;
    public final Object d;

    public vt(ut7 ut7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) ut7Var;
                sy5 sy5Var = (sy5) obj;
                oVar.i0.N.c(true, 0.0f);
                sy5Var.p = new au(oVar, f, (byte) 0);
                sy5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) ut7Var;
                k97 k97Var = (k97) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(k97Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
