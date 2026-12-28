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
                e31 e31Var = (e31) obj;
                if (e31Var.a.getTranslationX() == f) {
                    e31Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((xp7) ((mk4) obj).a).d.k(f);
                return;
            case 4:
                ow8 ow8Var = (ow8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                hhf hhfVar = ow8Var.c;
                int i2 = hhfVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        hhfVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    hhfVar.c(i2 - 1, true);
                }
                ow8Var.b = false;
                return;
            case 5:
                kz9 kz9Var = ((cz9) obj).a;
                if (kz9Var.w0 != f) {
                    kz9Var.w0 = f;
                    kz9Var.r();
                    kz9Var.f.requestLayout();
                    return;
                }
                return;
            case 6:
                wz9 wz9Var = (wz9) obj;
                wz9Var.i = f;
                ea4 ea4Var = wz9Var.f;
                if (ea4Var != null) {
                    ea4Var.R(f);
                    return;
                }
                return;
            default:
                ((jua) ((ti2) obj).c).d.k(f);
                return;
        }
    }
}
