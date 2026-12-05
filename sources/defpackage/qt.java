package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class qt implements Runnable {
    public final byte a;
    public final float b;
    public final nt7 c;
    public final Object d;

    public qt(nt7 nt7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) nt7Var;
                ny5 ny5Var = (ny5) obj;
                oVar.i0.N.c(true, 0.0f);
                ny5Var.p = new vt(oVar, f, (byte) 0);
                ny5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) nt7Var;
                e97 e97Var = (e97) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(e97Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
