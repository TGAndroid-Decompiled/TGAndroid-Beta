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
                u21 u21Var = (u21) obj;
                if (u21Var.a.getTranslationX() == f) {
                    u21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                yw8 yw8Var = (yw8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                suc sucVar = yw8Var.c;
                int i2 = sucVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        sucVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    sucVar.c(i2 - 1, true);
                }
                yw8Var.b = false;
                return;
            case 4:
                d0a d0aVar = ((sz9) obj).a;
                if (d0aVar.t0 != f) {
                    d0aVar.t0 = f;
                    d0aVar.r();
                    d0aVar.f.requestLayout();
                    return;
                }
                return;
            default:
                p0a p0aVar = (p0a) obj;
                p0aVar.i = f;
                r94 r94Var = p0aVar.f;
                if (r94Var != null) {
                    r94Var.R(f);
                    return;
                }
                return;
        }
    }
}
