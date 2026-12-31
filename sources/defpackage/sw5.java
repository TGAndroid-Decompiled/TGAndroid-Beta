package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class sw5 extends djf {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public c27 s;
    public final zw5 w;

    public sw5(zw5 zw5Var, Context context) {
        super(zw5Var, context);
        this.w = zw5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zw5 zw5Var = this.w;
        zw5Var.O1.setTranslationY(pm.M(64.0f) + pm.M(6.0f) + (zw5Var.w1 - zw5Var.u0));
        float f = zw5Var.h2 + zw5Var.n2;
        r5b r5bVar = zw5Var.s1;
        if (r5bVar.getVisibility() != 0) {
            this.f = f;
            this.h = f;
        } else {
            float f2 = this.h;
            if (f2 != f) {
                this.h = f;
                this.r = (f - this.f) * 0.10666667f;
            } else {
                f = f2;
            }
        }
        float f3 = this.f;
        if (f3 != f) {
            float f4 = this.r;
            float f5 = f3 + f4;
            this.f = f5;
            if (f4 > 0.0f && f5 > f) {
                this.f = f;
            } else if (f4 < 0.0f && f5 < f) {
                this.f = f;
            } else {
                invalidate();
            }
        }
        r5bVar.setTranslationY(zw5Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zw5 zw5Var = this.w;
        if (view == zw5Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - pm.M(4.0f), getMeasuredWidth(), view.getY() + zw5Var.d2 + 1.0f);
            canvas.drawColor(en2.p(ave.v0(null, ave.X5, false), (int) (zw5Var.a2 * 255.0f)));
            int p = en2.p(ave.v0(null, ave.X6, false), (int) (zw5Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + zw5Var.d2, getMeasuredWidth(), view.getY() + zw5Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c27 c27Var = this.s;
        if (c27Var != null) {
            ((mlf) c27Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new c27(view);
        }
    }
}
