package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class gv5 extends tfc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public er9 s;
    public final ov5 w;

    public gv5(ov5 ov5Var, Context context) {
        super(ov5Var, context);
        this.w = ov5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ov5 ov5Var = this.w;
        ov5Var.P1.setTranslationY(hl.M(64.0f) + hl.M(6.0f) + (ov5Var.x1 - ov5Var.t0));
        float f = ov5Var.i2 + ov5Var.o2;
        u6b u6bVar = ov5Var.t1;
        if (u6bVar.getVisibility() != 0) {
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
        u6bVar.setTranslationY(ov5Var.x1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov5 ov5Var = this.w;
        if (view == ov5Var.P1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - hl.M(4.0f), getMeasuredWidth(), view.getY() + ov5Var.e2 + 1.0f);
            canvas.drawColor(fn2.o(xrb.w0(null, xrb.d6, false), (int) (ov5Var.b2 * 255.0f)));
            int o = fn2.o(xrb.w0(null, xrb.d7, false), (int) (ov5Var.b2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + ov5Var.e2, getMeasuredWidth(), view.getY() + ov5Var.e2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        er9 er9Var = this.s;
        if (er9Var != null) {
            ((aic) er9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.n2 && this.s == null) {
            this.s = new er9(view);
        }
    }
}
