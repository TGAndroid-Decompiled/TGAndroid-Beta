package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class fu implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public fu(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((o) obj).i0.N.c(true, f);
                return;
            case 1:
                u21 u21Var = (u21) obj;
                if (u21Var.a.getTranslationX() == f) {
                    u21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ew8 ew8Var = (ew8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                ysc yscVar = ew8Var.c;
                int i2 = yscVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        yscVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    yscVar.c(i2 - 1, true);
                }
                ew8Var.b = false;
                return;
            case 4:
                dz9 dz9Var = ((sy9) obj).a;
                if (dz9Var.t0 != f) {
                    dz9Var.t0 = f;
                    dz9Var.r();
                    dz9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                pz9 pz9Var = (pz9) obj;
                pz9Var.i = f;
                b94 b94Var = pz9Var.f;
                if (b94Var != null) {
                    b94Var.R(f);
                    return;
                }
                return;
        }
    }
}
