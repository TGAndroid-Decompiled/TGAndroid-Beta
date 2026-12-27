package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class gv implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public gv(Object obj, float f, byte b) {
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
                ((o) obj).l0.Q.c(true, f);
                return;
            case 1:
                g41 g41Var = (g41) obj;
                if (g41Var.a.getTranslationX() == f) {
                    g41Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((bx7) ((kc5) obj).b).d.l(f);
                return;
            case 4:
                b59 b59Var = (b59) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                sqe sqeVar = b59Var.c;
                int i2 = sqeVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        sqeVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    sqeVar.c(i2 - 1, true);
                }
                b59Var.b = false;
                return;
            case 5:
                y8a y8aVar = ((n8a) obj).a;
                if (y8aVar.w0 != f) {
                    y8aVar.w0 = f;
                    y8aVar.r();
                    y8aVar.f.requestLayout();
                    return;
                }
                return;
            case 6:
                l9a l9aVar = (l9a) obj;
                l9aVar.i = f;
                td4 td4Var = l9aVar.f;
                if (td4Var != null) {
                    td4Var.R(f);
                    return;
                }
                return;
            default:
                ((k5b) ((gl2) obj).c).d.l(f);
                return;
        }
    }
}
