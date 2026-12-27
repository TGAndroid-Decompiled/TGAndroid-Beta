package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class cb5 implements wa5, fo0, fa5 {
    public final wa5 a;
    public final wa5 b;
    public final bq9 c = new bq9(0, false);
    public float d;

    public cb5(wa5 wa5Var, wa5 wa5Var2) {
        this.a = wa5Var;
        this.b = wa5Var2;
    }

    public static fa5 j(wa5 wa5Var) {
        if (wa5Var instanceof fa5) {
            fa5 fa5Var = (fa5) wa5Var;
            if (fa5Var.i()) {
                return fa5Var;
            }
        }
        return null;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final eo0 b() {
        eo0 eo0Var = new eo0(this, this, this);
        c(eo0Var);
        return eo0Var;
    }

    @Override
    public final void c(eo0 eo0Var) {
        this.c.add(eo0Var);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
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
            j(this.a).d(f3, f4, i2, canvas2, rectF2);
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
            j(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int f() {
        return k().f();
    }

    @Override
    public final int g() {
        return k().g();
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.h(f, f2, f3, f4, canvas);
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
            this.b.h(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final boolean i() {
        if (j(this.a) != null && j(this.b) != null) {
            return true;
        }
        return false;
    }

    public final fa5 k() {
        fa5 j = j(this.a);
        fa5 j2 = j(this.b);
        if (j.f() <= j2.f()) {
            return j;
        }
        return j2;
    }

    public final void l(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                eo0 eo0Var = (eo0) it.next();
                eo0Var.updateColors();
                eo0Var.invalidateSelf();
            }
        }
    }
}
