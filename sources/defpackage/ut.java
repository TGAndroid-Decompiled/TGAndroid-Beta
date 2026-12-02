package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class ut implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public ut(Object obj, float f, byte b) {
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
                j21 j21Var = (j21) obj;
                if (j21Var.a.getTranslationX() == f) {
                    j21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                kt8 kt8Var = (kt8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                kqc kqcVar = kt8Var.c;
                int i2 = kqcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        kqcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    kqcVar.c(i2 - 1, true);
                }
                kt8Var.b = false;
                return;
            case 4:
                ow9 ow9Var = ((dw9) obj).a;
                if (ow9Var.t0 != f) {
                    ow9Var.t0 = f;
                    ow9Var.r();
                    ow9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                bx9 bx9Var = (bx9) obj;
                bx9Var.i = f;
                t84 t84Var = bx9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    return;
                }
                return;
        }
    }
}
