package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class vt implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public vt(Object obj, float f, byte b) {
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
                k21 k21Var = (k21) obj;
                if (k21Var.a.getTranslationX() == f) {
                    k21Var.E.b();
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
                u84 u84Var = bx9Var.f;
                if (u84Var != null) {
                    u84Var.R(f);
                    return;
                }
                return;
        }
    }
}
