package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class gu implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public gu(Object obj, float f, byte b) {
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
                r21 r21Var = (r21) obj;
                if (r21Var.a.getTranslationX() == f) {
                    r21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                py8 py8Var = (py8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                byc bycVar = py8Var.c;
                int i2 = bycVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        bycVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    bycVar.c(i2 - 1, true);
                }
                py8Var.b = false;
                return;
            case 4:
                y1a y1aVar = ((n1a) obj).a;
                if (y1aVar.t0 != f) {
                    y1aVar.t0 = f;
                    y1aVar.r();
                    y1aVar.f.requestLayout();
                    return;
                }
                return;
            default:
                k2a k2aVar = (k2a) obj;
                k2aVar.i = f;
                o94 o94Var = k2aVar.f;
                if (o94Var != null) {
                    o94Var.R(f);
                    return;
                }
                return;
        }
    }
}
