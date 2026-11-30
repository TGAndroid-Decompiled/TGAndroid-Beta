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
                qr8 qr8Var = (qr8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                hoc hocVar = qr8Var.c;
                int i2 = hocVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        hocVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    hocVar.c(i2 - 1, true);
                }
                qr8Var.b = false;
                return;
            case 4:
                vu9 vu9Var = ((ku9) obj).a;
                if (vu9Var.t0 != f) {
                    vu9Var.t0 = f;
                    vu9Var.r();
                    vu9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                jv9 jv9Var = (jv9) obj;
                jv9Var.i = f;
                d74 d74Var = jv9Var.f;
                if (d74Var != null) {
                    d74Var.R(f);
                    return;
                }
                return;
        }
    }
}
