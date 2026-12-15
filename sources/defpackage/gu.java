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
                ax8 ax8Var = (ax8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                uuc uucVar = ax8Var.c;
                int i2 = uucVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        uucVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    uucVar.c(i2 - 1, true);
                }
                ax8Var.b = false;
                return;
            case 4:
                f0a f0aVar = ((uz9) obj).a;
                if (f0aVar.t0 != f) {
                    f0aVar.t0 = f;
                    f0aVar.r();
                    f0aVar.f.requestLayout();
                    return;
                }
                return;
            default:
                r0a r0aVar = (r0a) obj;
                r0aVar.i = f;
                r94 r94Var = r0aVar.f;
                if (r94Var != null) {
                    r94Var.R(f);
                    return;
                }
                return;
        }
    }
}
