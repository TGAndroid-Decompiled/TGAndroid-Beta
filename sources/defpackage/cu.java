package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class cu implements Runnable {
    public final byte a;
    public final float b;
    public final qv7 c;
    public final Object d;

    public cu(qv7 qv7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) qv7Var;
                v06 v06Var = (v06) obj;
                oVar.i0.N.c(true, 0.0f);
                v06Var.p = new gu(oVar, f, (byte) 0);
                v06Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) qv7Var;
                db7 db7Var = (db7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(db7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
