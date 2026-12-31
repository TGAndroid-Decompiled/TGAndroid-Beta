package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.l;
public final class pu implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;
    public final Object d;

    public pu(Object obj, Object obj2, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l lVar = (l) obj2;
                wx5 wx5Var = (wx5) obj;
                lVar.l0.Q.c(true, 0.0f);
                wx5Var.p = new tu(lVar, f, (byte) 0);
                wx5Var.c0();
                return;
            case 1:
                int i = LocalTranslate.a;
                ((rjf) obj2).a((String) obj, Float.valueOf(f));
                return;
            default:
                MediaController mediaController = (MediaController) obj2;
                z77 z77Var = (z77) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(z77Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    return;
                }
                return;
        }
    }
}
