package defpackage;

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;
public final class su implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public su(Object obj, float f, byte b) {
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
                ((l) obj).l0.Q.c(true, f);
                return;
            case 1:
                f31 f31Var = (f31) obj;
                if (f31Var.a.getTranslationX() == f) {
                    f31Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((cr7) ((nk4) obj).a).d.k(f);
                return;
            case 4:
                fy8 fy8Var = (fy8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                flf flfVar = fy8Var.c;
                int i2 = flfVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        flfVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    flfVar.c(i2 - 1, true);
                }
                fy8Var.b = false;
                return;
            case 5:
                d1a d1aVar = ((v0a) obj).a;
                if (d1aVar.w0 != f) {
                    d1aVar.w0 = f;
                    d1aVar.r();
                    d1aVar.f.requestLayout();
                    return;
                }
                return;
            case 6:
                p1a p1aVar = (p1a) obj;
                p1aVar.i = f;
                fa4 fa4Var = p1aVar.f;
                if (fa4Var != null) {
                    fa4Var.R(f);
                    return;
                }
                return;
            default:
                ((dwa) ((ui2) obj).c).d.k(f);
                return;
        }
    }
}
