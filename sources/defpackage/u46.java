package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class u46 extends cvc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public e29 s;
    public final c56 w;

    public u46(c56 c56Var, Context context) {
        super(c56Var, context);
        this.w = c56Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c56 c56Var = this.w;
        c56Var.O1.setTranslationY(cm.M(64.0f) + cm.M(6.0f) + (c56Var.w1 - c56Var.u0));
        float f = c56Var.h2 + c56Var.n2;
        rkb rkbVar = c56Var.s1;
        if (rkbVar.getVisibility() != 0) {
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
        rkbVar.setTranslationY(c56Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c56 c56Var = this.w;
        if (view == c56Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - cm.M(4.0f), getMeasuredWidth(), view.getY() + c56Var.d2 + 1.0f);
            canvas.drawColor(lq2.o(j6c.v0(null, j6c.X5, false), (int) (c56Var.a2 * 255.0f)));
            int o = lq2.o(j6c.v0(null, j6c.X6, false), (int) (c56Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + c56Var.d2, getMeasuredWidth(), view.getY() + c56Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e29 e29Var = this.s;
        if (e29Var != null) {
            ((nxc) e29Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new e29(view);
        }
    }
}
