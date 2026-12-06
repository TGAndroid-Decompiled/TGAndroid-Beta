package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class o35 implements l35, mm0, u25 {
    public final l35 a;
    public final l35 b;
    public final qf9 c = new qf9(0, false);
    public float d;

    public o35(l35 l35Var, l35 l35Var2) {
        this.a = l35Var;
        this.b = l35Var2;
    }

    public static u25 h(l35 l35Var) {
        if (l35Var instanceof u25) {
            u25 u25Var = (u25) l35Var;
            if (u25Var.g()) {
                return u25Var;
            }
        }
        return null;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.B(f, f2, f3, f4, canvas);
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
            this.b.B(f5, f6, f7, f8, canvas3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int a() {
        return i().a();
    }

    @Override
    public final lm0 b() {
        lm0 lm0Var = new lm0(this, this, this);
        c(lm0Var);
        return lm0Var;
    }

    @Override
    public final void c(lm0 lm0Var) {
        this.c.add(lm0Var);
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
            h(this.a).d(f3, f4, i2, canvas2, rectF2);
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
            h(this.b).d(f3, f4, i3, canvas3, rectF3);
            if (this.d < 1.0f) {
                canvas3.restore();
            }
        }
    }

    @Override
    public final int e() {
        return i().e();
    }

    @Override
    public final int f() {
        return i().f();
    }

    @Override
    public final boolean g() {
        if (h(this.a) != null && h(this.b) != null) {
            return true;
        }
        return false;
    }

    public final u25 i() {
        u25 h = h(this.a);
        u25 h2 = h(this.b);
        if (h.e() <= h2.e()) {
            return h;
        }
        return h2;
    }

    public final void j(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                lm0 lm0Var = (lm0) it.next();
                lm0Var.updateColors();
                lm0Var.invalidateSelf();
            }
        }
    }
}
