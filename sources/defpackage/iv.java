package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class iv implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public iv(Object obj, float f, byte b) {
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
                k41 k41Var = (k41) obj;
                if (k41Var.a.getTranslationX() == f) {
                    k41Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((rw7) ((jo4) obj).b).d.k(f);
                return;
            case 4:
                h49 h49Var = (h49) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                b6d b6dVar = h49Var.c;
                int i2 = b6dVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        b6dVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    b6dVar.c(i2 - 1, true);
                }
                h49Var.b = false;
                return;
            case 5:
                f8a f8aVar = ((u7a) obj).a;
                if (f8aVar.w0 != f) {
                    f8aVar.w0 = f;
                    f8aVar.r();
                    f8aVar.f.requestLayout();
                    return;
                }
                return;
            case 6:
                s8a s8aVar = (s8a) obj;
                s8aVar.i = f;
                yd4 yd4Var = s8aVar.f;
                if (yd4Var != null) {
                    yd4Var.R(f);
                    return;
                }
                return;
            default:
                ((s4b) ((nl2) obj).c).d.k(f);
                return;
        }
    }
}
