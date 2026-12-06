package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class nx5 extends sjc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public ou9 s;
    public final vx5 w;

    public nx5(vx5 vx5Var, Context context) {
        super(vx5Var, context);
        this.w = vx5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vx5 vx5Var = this.w;
        vx5Var.L1.setTranslationY(ul.M(64.0f) + ul.M(6.0f) + (vx5Var.t1 - vx5Var.r0));
        float f = vx5Var.e2 + vx5Var.k2;
        pab pabVar = vx5Var.p1;
        if (pabVar.getVisibility() != 0) {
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
        pabVar.setTranslationY(vx5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vx5 vx5Var = this.w;
        if (view == vx5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - ul.M(4.0f), getMeasuredWidth(), view.getY() + vx5Var.a2 + 1.0f);
            canvas.drawColor(qo2.o(svb.x0(null, svb.d6, false), (int) (vx5Var.X1 * 255.0f)));
            int o = qo2.o(svb.x0(null, svb.d7, false), (int) (vx5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + vx5Var.a2, getMeasuredWidth(), view.getY() + vx5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ou9 ou9Var = this.s;
        if (ou9Var != null) {
            ((ylc) ou9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new ou9(view);
        }
    }
}
