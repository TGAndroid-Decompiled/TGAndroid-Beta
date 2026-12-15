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
                xw8 xw8Var = (xw8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                quc qucVar = xw8Var.c;
                int i2 = qucVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        qucVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    qucVar.c(i2 - 1, true);
                }
                xw8Var.b = false;
                return;
            case 4:
                c0a c0aVar = ((rz9) obj).a;
                if (c0aVar.t0 != f) {
                    c0aVar.t0 = f;
                    c0aVar.r();
                    c0aVar.f.requestLayout();
                    return;
                }
                return;
            default:
                o0a o0aVar = (o0a) obj;
                o0aVar.i = f;
                q94 q94Var = o0aVar.f;
                if (q94Var != null) {
                    q94Var.R(f);
                    return;
                }
                return;
        }
    }
}
