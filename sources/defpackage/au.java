package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class au implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public au(Object obj, float f, byte b) {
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
                p21 p21Var = (p21) obj;
                if (p21Var.a.getTranslationX() == f) {
                    p21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                zu8 zu8Var = (zu8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                gsc gscVar = zu8Var.c;
                int i2 = gscVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        gscVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    gscVar.c(i2 - 1, true);
                }
                zu8Var.b = false;
                return;
            case 4:
                hy9 hy9Var = ((wx9) obj).a;
                if (hy9Var.t0 != f) {
                    hy9Var.t0 = f;
                    hy9Var.r();
                    hy9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                uy9 uy9Var = (uy9) obj;
                uy9Var.i = f;
                x84 x84Var = uy9Var.f;
                if (x84Var != null) {
                    x84Var.R(f);
                    return;
                }
                return;
        }
    }
}
