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
                ((o) obj).i0.N.c(true, f);
                return;
            case 1:
                l21 l21Var = (l21) obj;
                if (l21Var.a.getTranslationX() == f) {
                    l21Var.E.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                pq8 pq8Var = (pq8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                jnc jncVar = pq8Var.c;
                int i2 = jncVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        jncVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    jncVar.c(i2 - 1, true);
                }
                pq8Var.b = false;
                return;
            case 4:
                wt9 wt9Var = ((lt9) obj).a;
                if (wt9Var.t0 != f) {
                    wt9Var.t0 = f;
                    wt9Var.r();
                    wt9Var.f.requestLayout();
                    return;
                }
                return;
            default:
                ku9 ku9Var = (ku9) obj;
                ku9Var.i = f;
                v74 v74Var = ku9Var.f;
                if (v74Var != null) {
                    v74Var.R(f);
                    return;
                }
                return;
        }
    }
}
