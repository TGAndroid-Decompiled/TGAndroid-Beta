package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import java.util.Iterator;
public final class ib5 implements cb5, jo0, la5 {
    public final cb5 a;
    public final cb5 b;
    public final hq9 c = new hq9(0, false);
    public float d;

    public ib5(cb5 cb5Var, cb5 cb5Var2) {
        this.a = cb5Var;
        this.b = cb5Var2;
    }

    public static la5 j(cb5 cb5Var) {
        if (cb5Var instanceof la5) {
            la5 la5Var = (la5) cb5Var;
            if (la5Var.i()) {
                return la5Var;
            }
        }
        return null;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final io0 b() {
        io0 io0Var = new io0(this, this, this);
        c(io0Var);
        return io0Var;
    }

    @Override
    public final void c(io0 io0Var) {
        this.c.add(io0Var);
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
    public final int e() {
        return k().e();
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

    public final la5 k() {
        la5 j = j(this.a);
        la5 j2 = j(this.b);
        if (j.e() <= j2.e()) {
            return j;
        }
        return j2;
    }

    public final void l(float f) {
        if (this.d != f) {
            this.d = f;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                io0 io0Var = (io0) it.next();
                io0Var.updateColors();
                io0Var.invalidateSelf();
            }
        }
    }
}
