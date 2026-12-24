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
                m41 m41Var = (m41) obj;
                if (m41Var.a.getTranslationX() == f) {
                    m41Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((fx7) ((lo4) obj).b).d.k(f);
                return;
            case 4:
                g59 g59Var = (g59) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                l7d l7dVar = g59Var.c;
                int i2 = l7dVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        l7dVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    l7dVar.c(i2 - 1, true);
                }
                g59Var.b = false;
                return;
            case 5:
                f9a f9aVar = ((u8a) obj).a;
                if (f9aVar.w0 != f) {
                    f9aVar.w0 = f;
                    f9aVar.r();
                    f9aVar.f.requestLayout();
                    return;
                }
                return;
            case 6:
                s9a s9aVar = (s9a) obj;
                s9aVar.i = f;
                ae4 ae4Var = s9aVar.f;
                if (ae4Var != null) {
                    ae4Var.R(f);
                    return;
                }
                return;
            default:
                ((r5b) ((pl2) obj).c).d.k(f);
                return;
        }
    }
}
