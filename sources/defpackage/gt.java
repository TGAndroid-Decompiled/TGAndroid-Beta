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
                us8 us8Var = (us8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                mpc mpcVar = us8Var.c;
                int i2 = mpcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        mpcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    mpcVar.c(i2 - 1, true);
                }
                us8Var.b = false;
                return;
            case 4:
                xv9 xv9Var = ((mv9) obj).a;
                if (xv9Var.t0 != f) {
                    xv9Var.t0 = f;
                    xv9Var.r();
                    xv9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                lw9 lw9Var = (lw9) obj;
                lw9Var.i = f;
                z74 z74Var = lw9Var.f;
                if (z74Var != null) {
                    z74Var.R(f);
                    return;
                }
                return;
        }
    }
}
