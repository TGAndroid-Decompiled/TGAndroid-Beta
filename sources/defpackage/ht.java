package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class ht implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public ht(Object obj, float f, byte b) {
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
                m11 m11Var = (m11) obj;
                if (m11Var.a.getTranslationX() == f) {
                    m11Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                iq8 iq8Var = (iq8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                ymc ymcVar = iq8Var.c;
                int i2 = ymcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        ymcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    ymcVar.c(i2 - 1, true);
                }
                iq8Var.b = false;
                return;
            case 4:
                ot9 ot9Var = ((dt9) obj).a;
                if (ot9Var.t0 != f) {
                    ot9Var.t0 = f;
                    ot9Var.r();
                    ot9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                au9 au9Var = (au9) obj;
                au9Var.i = f;
                b74 b74Var = au9Var.f;
                if (b74Var != null) {
                    b74Var.R(f);
                    return;
                }
                return;
        }
    }
}
