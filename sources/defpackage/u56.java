package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class u56 extends vge {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public sh8 s;
    public final c66 w;

    public u56(c66 c66Var, Context context) {
        super(c66Var, context);
        this.w = c66Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c66 c66Var = this.w;
        c66Var.O1.setTranslationY(an.M(64.0f) + an.M(6.0f) + (c66Var.w1 - c66Var.u0));
        float f = c66Var.h2 + c66Var.n2;
        hmb hmbVar = c66Var.s1;
        if (hmbVar.getVisibility() != 0) {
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
        hmbVar.setTranslationY(c66Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c66 c66Var = this.w;
        if (view == c66Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - an.M(4.0f), getMeasuredWidth(), view.getY() + c66Var.d2 + 1.0f);
            canvas.drawColor(gr2.p(ord.v0(null, ord.X5, false), (int) (c66Var.a2 * 255.0f)));
            int p = gr2.p(ord.v0(null, ord.X6, false), (int) (c66Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + c66Var.d2, getMeasuredWidth(), view.getY() + c66Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sh8 sh8Var = this.s;
        if (sh8Var != null) {
            ((fje) sh8Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new sh8(view);
        }
    }
}
