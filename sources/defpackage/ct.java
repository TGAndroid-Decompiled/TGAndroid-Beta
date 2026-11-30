package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.o;
public final class ct implements Runnable {
    public final byte a;
    public final float b;
    public final ap7 c;
    public final Object d;

    public ct(ap7 ap7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.d = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) ap7Var;
                gv5 gv5Var = (gv5) obj;
                oVar.i0.N.c(true, 0.0f);
                gv5Var.p = new ht(oVar, f, (byte) 0);
                gv5Var.c0();
                return;
            default:
                MediaController mediaController = (MediaController) ap7Var;
                y57 y57Var = (y57) obj;
                String[] strArr = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(y57Var)) {
                        mediaController.l0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    return;
                }
                return;
        }
    }
}
