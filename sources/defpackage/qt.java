package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class qt implements Runnable {
    public final byte a;
    public final float b;
    public final as7 c;
    public final Object d;

    public qt(as7 as7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = as7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) as7Var;
                dy5 dy5Var = (dy5) obj;
                oVar.i0.N.c(true, 0.0f);
                dy5Var.p = new vt(oVar, f, (byte) 0);
                dy5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) as7Var;
                u87 u87Var = (u87) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(u87Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
