package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class c06 extends gpc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public on9 s;
    public final k06 w;

    public c06(k06 k06Var, Context context) {
        super(k06Var, context);
        this.w = k06Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k06 k06Var = this.w;
        k06Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (k06Var.t1 - k06Var.r0));
        float f = k06Var.e2 + k06Var.k2;
        teb tebVar = k06Var.p1;
        if (tebVar.getVisibility() != 0) {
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
        tebVar.setTranslationY(k06Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k06 k06Var = this.w;
        if (view == k06Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + k06Var.a2 + 1.0f);
            canvas.drawColor(fp2.p(p0c.v0(null, p0c.X5, false), (int) (k06Var.X1 * 255.0f)));
            int p = fp2.p(p0c.v0(null, p0c.X6, false), (int) (k06Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + k06Var.a2, getMeasuredWidth(), view.getY() + k06Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        on9 on9Var = this.s;
        if (on9Var != null) {
            ((rrc) on9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new on9(view);
        }
    }
}
