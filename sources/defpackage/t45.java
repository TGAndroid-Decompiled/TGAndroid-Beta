package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class t45 implements q45, sm0, z35 {
    public final q45 a;
    public final q45 b;
    public final lg9 c = new lg9(0, false);
    public float d;

    public t45(q45 q45Var, q45 q45Var2) {
        this.a = q45Var;
        this.b = q45Var2;
    }

    public static z35 h(q45 q45Var) {
        if (q45Var instanceof z35) {
            z35 z35Var = (z35) q45Var;
            if (z35Var.g()) {
                return z35Var;
            }
        }
        return null;
    }

    @Override
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        float f6;
        float f7;
        float f8;
        Canvas canvas2;
        if (this.d < 1.0f) {
            this.a.P(f, f2, f3, f4, canvas);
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
            this.b.P(f5, f6, f7, f8, canvas3);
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
    public final rm0 b() {
        rm0 rm0Var = new rm0(this, this, this);
        c(rm0Var);
        return rm0Var;
    }

    @Override
    public final void c(rm0 rm0Var) {
        this.c.add(rm0Var);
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

    public final z35 i() {
        z35 h = h(this.a);
        z35 h2 = h(this.b);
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
                rm0 rm0Var = (rm0) it.next();
                rm0Var.updateColors();
                rm0Var.invalidateSelf();
            }
        }
    }
}
