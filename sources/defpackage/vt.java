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
                tu8 tu8Var = (tu8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                yrc yrcVar = tu8Var.c;
                int i2 = yrcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        yrcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    yrcVar.c(i2 - 1, true);
                }
                tu8Var.b = false;
                return;
            case 4:
                wx9 wx9Var = ((lx9) obj).a;
                if (wx9Var.t0 != f) {
                    wx9Var.t0 = f;
                    wx9Var.r();
                    wx9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                jy9 jy9Var = (jy9) obj;
                jy9Var.i = f;
                t84 t84Var = jy9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    return;
                }
                return;
        }
    }
}
