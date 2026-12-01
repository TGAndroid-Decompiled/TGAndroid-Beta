package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class f25 implements c25, vl0, l15 {
    public final c25 a;
    public final c25 b;
    public final kd9 c = new kd9(0, false);
    public float d;

    public f25(c25 c25Var, c25 c25Var2) {
        this.a = c25Var;
        this.b = c25Var2;
    }

    public static l15 i(c25 c25Var) {
        if (c25Var instanceof l15) {
            l15 l15Var = (l15) c25Var;
            if (l15Var.h()) {
                return l15Var;
            }
        }
        return null;
    }

    @Override
    public final int a() {
        return j().a();
    }

    @Override
    public final ul0 b() {
        ul0 ul0Var = new ul0(this, this, this);
        c(ul0Var);
        return ul0Var;
    }

    @Override
    public final void c(ul0 ul0Var) {
        this.c.add(ul0Var);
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
            i(this.a).d(f3, f4, i2, canvas2, rectF2);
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
            i(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.e(f, f2, f3, f4, canvas);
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
            this.b.e(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int f() {
        return j().f();
    }

    @Override
    public final int g() {
        return j().g();
    }

    @Override
    public final boolean h() {
        if (i(this.a) != null && i(this.b) != null) {
            return true;
        }
        return false;
    }

    public final l15 j() {
        l15 i = i(this.a);
        l15 i2 = i(this.b);
        if (i.f() <= i2.f()) {
            return i;
        }
        return i2;
    }

    public final void k(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ul0 ul0Var = (ul0) it.next();
                ul0Var.updateColors();
                ul0Var.invalidateSelf();
            }
        }
    }
}
