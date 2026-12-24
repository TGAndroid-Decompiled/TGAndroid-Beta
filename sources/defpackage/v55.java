package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class v55 implements p55, rm0, y45 {
    public final p55 a;
    public final p55 b;
    public final oj9 c = new oj9(0, false);
    public float d;

    public v55(p55 p55Var, p55 p55Var2) {
        this.a = p55Var;
        this.b = p55Var2;
    }

    public static y45 j(p55 p55Var) {
        if (p55Var instanceof y45) {
            y45 y45Var = (y45) p55Var;
            if (y45Var.i()) {
                return y45Var;
            }
        }
        return null;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final qm0 b() {
        qm0 qm0Var = new qm0(this, this, this);
        c(qm0Var);
        return qm0Var;
    }

    @Override
    public final void c(qm0 qm0Var) {
        this.c.add(qm0Var);
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        if (this.d < 1.0f) {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            j(this.a).e(f3, f4, i2, canvas2, rectF2);
        } else {
            f3 = f;
            f4 = f2;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        float f5 = this.d;
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas2.saveLayerAlpha(null, (int) (f5 * 255.0f));
            }
            RectF rectF3 = rectF2;
            Canvas canvas3 = canvas2;
            int i3 = i2;
            j(this.b).e(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.f(f, f2, f3, f4, canvas);
            f5 = f;
            canvas2 = canvas;
            f8 = f4;
            f7 = f3;
            f6 = f2;
        } else {
            f5 = f;
            f6 = f2;
            f7 = f3;
            f8 = f4;
            canvas2 = canvas;
        }
        float f9 = this.d;
        if (f9 > 0.0f) {
            if (f9 < 1.0f) {
                canvas2.saveLayerAlpha(f5, f6, f7, f8, (int) (f9 * 255.0f));
            }
            Canvas canvas3 = canvas2;
            this.b.f(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int g() {
        return k().g();
    }

    @Override
    public final int h() {
        return k().h();
    }

    @Override
    public final boolean i() {
        if (j(this.a) != null && j(this.b) != null) {
            return true;
        }
        return false;
    }

    public final y45 k() {
        y45 j = j(this.a);
        y45 j2 = j(this.b);
        if (j.g() <= j2.g()) {
            return j;
        }
        return j2;
    }

    public final void l(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                qm0 qm0Var = (qm0) it.next();
                qm0Var.updateColors();
                qm0Var.invalidateSelf();
            }
        }
    }
}
