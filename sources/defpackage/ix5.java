package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ix5 extends ljc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public du9 s;
    public final qx5 w;

    public ix5(qx5 qx5Var, Context context) {
        super(qx5Var, context);
        this.w = qx5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qx5 qx5Var = this.w;
        qx5Var.L1.setTranslationY(pl.M(64.0f) + pl.M(6.0f) + (qx5Var.t1 - qx5Var.r0));
        float f = qx5Var.e2 + qx5Var.k2;
        gab gabVar = qx5Var.p1;
        if (gabVar.getVisibility() != 0) {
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
        gabVar.setTranslationY(qx5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qx5 qx5Var = this.w;
        if (view == qx5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - pl.M(4.0f), getMeasuredWidth(), view.getY() + qx5Var.a2 + 1.0f);
            canvas.drawColor(mo2.o(lvb.w0(null, lvb.d6, false), (int) (qx5Var.X1 * 255.0f)));
            int o = mo2.o(lvb.w0(null, lvb.d7, false), (int) (qx5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + qx5Var.a2, getMeasuredWidth(), view.getY() + qx5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        du9 du9Var = this.s;
        if (du9Var != null) {
            ((rlc) du9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new du9(view);
        }
    }
}
