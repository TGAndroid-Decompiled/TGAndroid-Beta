package defpackage;

import org.telegram.ui.l;
import org.telegram.ui.web.HttpGetFileTask;
public final class tu implements Runnable {
    public final byte a;
    public final float b;
    public final Object c;

    public tu(Object obj, float f, byte b) {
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
                t21 t21Var = (t21) obj;
                if (t21Var.a.getTranslationX() == f) {
                    t21Var.H.b();
                    return;
                }
                return;
            case 2:
                HttpGetFileTask.a((HttpGetFileTask) obj, f);
                return;
            case 3:
                ((xm7) ((ej4) obj).b).d.k(f);
                return;
            case 4:
                ft8 ft8Var = (ft8) obj;
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                itf itfVar = ft8Var.c;
                int i2 = itfVar.x;
                if (i > 0) {
                    if (i2 < 2) {
                        itfVar.c(i2 + 1, true);
                    }
                } else if (i2 > 0) {
                    itfVar.c(i2 - 1, true);
                }
                ft8Var.b = false;
                return;
            case 5:
                ev9 ev9Var = ((xu9) obj).a;
                if (ev9Var.w0 != f) {
                    ev9Var.w0 = f;
                    ev9Var.r();
                    ev9Var.f.requestLayout();
                    return;
                }
                return;
            case 6:
                qv9 qv9Var = (qv9) obj;
                qv9Var.i = f;
                e84 e84Var = qv9Var.f;
                if (e84Var != null) {
                    e84Var.R(f);
                    return;
                }
                return;
            default:
                ((mpa) ((hh2) obj).c).d.k(f);
                return;
        }
    }
}
