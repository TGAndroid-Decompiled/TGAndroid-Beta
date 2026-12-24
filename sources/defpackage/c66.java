package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class c66 extends pxc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public xh8 s;
    public final k66 w;

    public c66(k66 k66Var, Context context) {
        super(k66Var, context);
        this.w = k66Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k66 k66Var = this.w;
        k66Var.O1.setTranslationY(cn.M(64.0f) + cn.M(6.0f) + (k66Var.w1 - k66Var.u0));
        float f = k66Var.h2 + k66Var.n2;
        omb ombVar = k66Var.s1;
        if (ombVar.getVisibility() != 0) {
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
        ombVar.setTranslationY(k66Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k66 k66Var = this.w;
        if (view == k66Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - cn.M(4.0f), getMeasuredWidth(), view.getY() + k66Var.d2 + 1.0f);
            canvas.drawColor(or2.p(l8c.v0(null, l8c.X5, false), (int) (k66Var.a2 * 255.0f)));
            int p = or2.p(l8c.v0(null, l8c.X6, false), (int) (k66Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + k66Var.d2, getMeasuredWidth(), view.getY() + k66Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xh8 xh8Var = this.s;
        if (xh8Var != null) {
            ((zzc) xh8Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new xh8(view);
        }
    }
}
