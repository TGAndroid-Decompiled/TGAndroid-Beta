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
                uw8 uw8Var = (uw8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                iuc iucVar = uw8Var.c;
                int i2 = iucVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        iucVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    iucVar.c(i2 - 1, true);
                }
                uw8Var.b = false;
                return;
            case 4:
                zz9 zz9Var = ((oz9) obj).a;
                if (zz9Var.t0 != f) {
                    zz9Var.t0 = f;
                    zz9Var.r();
                    zz9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                l0a l0aVar = (l0a) obj;
                l0aVar.i = f;
                o94 o94Var = l0aVar.f;
                if (o94Var != null) {
                    o94Var.R(f);
                    return;
                }
                return;
        }
    }
}
