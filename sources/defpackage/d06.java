package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class d06 extends i7f {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public wa7 s;
    public final k06 w;

    public d06(k06 k06Var, Context context) {
        super(k06Var, context);
        this.w = k06Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k06 k06Var = this.w;
        k06Var.O1.setTranslationY(nm.M(64.0f) + nm.M(6.0f) + (k06Var.w1 - k06Var.u0));
        float f = k06Var.h2 + k06Var.n2;
        zab zabVar = k06Var.s1;
        if (zabVar.getVisibility() != 0) {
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
        zabVar.setTranslationY(k06Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k06 k06Var = this.w;
        if (view == k06Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - nm.M(4.0f), getMeasuredWidth(), view.getY() + k06Var.d2 + 1.0f);
            canvas.drawColor(ro2.p(aje.v0(null, aje.X5, false), (int) (k06Var.a2 * 255.0f)));
            int p = ro2.p(aje.v0(null, aje.X6, false), (int) (k06Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + k06Var.d2, getMeasuredWidth(), view.getY() + k06Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wa7 wa7Var = this.s;
        if (wa7Var != null) {
            ((p9f) wa7Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new wa7(view);
        }
    }
}
