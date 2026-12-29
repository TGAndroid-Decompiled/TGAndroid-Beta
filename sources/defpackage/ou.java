package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.l;
public final class ou implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;
    public final Object d;

    public ou(Object obj, Object obj2, float f, byte b) {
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
                h16 h16Var = (h16) obj;
                lVar.l0.Q.c(true, 0.0f);
                h16Var.p = new su(lVar, f, (byte) 0);
                h16Var.c0();
                return;
            case 1:
                int i = LocalTranslate.a;
                ((nbf) obj2).a((String) obj, Float.valueOf(f));
                return;
            default:
                MediaController mediaController = (MediaController) obj2;
                dc7 dc7Var = (dc7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (mediaController.m0 != null && mediaController.y0 != null && !mediaController.k0) {
                    if (mediaController.K(dc7Var)) {
                        mediaController.f0(mediaController.y0, f);
                    }
                    mediaController.m0.g0();
                    return;
                }
                return;
        }
    }
}
