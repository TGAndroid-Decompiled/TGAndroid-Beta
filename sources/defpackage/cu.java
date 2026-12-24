package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class cu implements Runnable {
    public final byte a;
    public final float b;
    public final tw7 c;
    public final Object d;

    public cu(tw7 tw7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) tw7Var;
                g16 g16Var = (g16) obj;
                oVar.i0.N.c(true, 0.0f);
                g16Var.p = new gu(oVar, f, (byte) 0);
                g16Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) tw7Var;
                fc7 fc7Var = (fc7) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(fc7Var)) {
                        mediaController.f0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
