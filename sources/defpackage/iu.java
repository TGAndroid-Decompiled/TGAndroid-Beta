package defpackage;

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;
public final class iu implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public iu(Object obj, float f, byte b) {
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
                m31 m31Var = (m31) obj;
                if (m31Var.a.getTranslationX() == f) {
                    m31Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((uv7) ((hn4) obj).b).d.k(f);
                return;
            case 4:
                t39 t39Var = (t39) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                c5d c5dVar = t39Var.c;
                int i2 = c5dVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        c5dVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    c5dVar.c(i2 - 1, true);
                }
                t39Var.b = false;
                return;
            case 5:
                r7a r7aVar = ((g7a) obj).a;
                if (r7aVar.w0 != f) {
                    r7aVar.w0 = f;
                    r7aVar.r();
                    r7aVar.f.requestLayout();
                    return;
                }
                return;
            case 6:
                d8a d8aVar = (d8a) obj;
                d8aVar.i = f;
                vc4 vc4Var = d8aVar.f;
                if (vc4Var != null) {
                    vc4Var.R(f);
                    return;
                }
                return;
            default:
                ((v3b) ((mk2) obj).c).d.k(f);
                return;
        }
    }
}
