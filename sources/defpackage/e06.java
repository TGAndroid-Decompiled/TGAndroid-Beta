package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class e06 extends abf {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public cc7 s;
    public final l06 w;

    public e06(l06 l06Var, Context context) {
        super(l06Var, context);
        this.w = l06Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        l06 l06Var = this.w;
        l06Var.O1.setTranslationY(nm.M(64.0f) + nm.M(6.0f) + (l06Var.w1 - l06Var.u0));
        float f = l06Var.h2 + l06Var.n2;
        scb scbVar = l06Var.s1;
        if (scbVar.getVisibility() != 0) {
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
        scbVar.setTranslationY(l06Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l06 l06Var = this.w;
        if (view == l06Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - nm.M(4.0f), getMeasuredWidth(), view.getY() + l06Var.d2 + 1.0f);
            canvas.drawColor(so2.p(yle.v0(null, yle.X5, false), (int) (l06Var.a2 * 255.0f)));
            int p = so2.p(yle.v0(null, yle.X6, false), (int) (l06Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + l06Var.d2, getMeasuredWidth(), view.getY() + l06Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cc7 cc7Var = this.s;
        if (cc7Var != null) {
            ((jdf) cc7Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new cc7(view);
        }
    }
}
