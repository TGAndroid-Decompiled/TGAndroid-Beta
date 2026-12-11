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
                vv8 vv8Var = (vv8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                psc pscVar = vv8Var.c;
                int i2 = pscVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        pscVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    pscVar.c(i2 - 1, true);
                }
                vv8Var.b = false;
                return;
            case 4:
                uy9 uy9Var = ((jy9) obj).a;
                if (uy9Var.t0 != f) {
                    uy9Var.t0 = f;
                    uy9Var.r();
                    uy9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                gz9 gz9Var = (gz9) obj;
                gz9Var.i = f;
                a94 a94Var = gz9Var.f;
                if (a94Var != null) {
                    a94Var.R(f);
                    return;
                }
                return;
        }
    }
}
