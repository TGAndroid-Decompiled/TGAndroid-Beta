package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class gt implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public gt(Object obj, float f, byte b) {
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
                x11 x11Var = (x11) obj;
                if (x11Var.a.getTranslationX() == f) {
                    x11Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                vs8 vs8Var = (vs8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                ppc ppcVar = vs8Var.c;
                int i2 = ppcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        ppcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    ppcVar.c(i2 - 1, true);
                }
                vs8Var.b = false;
                return;
            case 4:
                yv9 yv9Var = ((nv9) obj).a;
                if (yv9Var.t0 != f) {
                    yv9Var.t0 = f;
                    yv9Var.r();
                    yv9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                mw9 mw9Var = (mw9) obj;
                mw9Var.i = f;
                y74 y74Var = mw9Var.f;
                if (y74Var != null) {
                    y74Var.R(f);
                    return;
                }
                return;
        }
    }
}
