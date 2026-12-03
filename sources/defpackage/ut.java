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
                jt8 jt8Var = (jt8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                jqc jqcVar = jt8Var.c;
                int i2 = jqcVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        jqcVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    jqcVar.c(i2 - 1, true);
                }
                jt8Var.b = false;
                return;
            case 4:
                nw9 nw9Var = ((cw9) obj).a;
                if (nw9Var.t0 != f) {
                    nw9Var.t0 = f;
                    nw9Var.r();
                    nw9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                ax9 ax9Var = (ax9) obj;
                ax9Var.i = f;
                t84 t84Var = ax9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    return;
                }
                return;
        }
    }
}
