package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class nz5 extends bmc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public bn9 s;
    public final wz5 w;

    public nz5(wz5 wz5Var, Context context) {
        super(wz5Var, context);
        this.w = wz5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wz5 wz5Var = this.w;
        wz5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (wz5Var.t1 - wz5Var.r0));
        float f = wz5Var.e2 + wz5Var.k2;
        wcb wcbVar = wz5Var.p1;
        if (wcbVar.getVisibility() != 0) {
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
        wcbVar.setTranslationY(wz5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wz5 wz5Var = this.w;
        if (view == wz5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + wz5Var.a2 + 1.0f);
            canvas.drawColor(hp2.o(cyb.v0(null, cyb.X5, false), (int) (wz5Var.X1 * 255.0f)));
            int o = hp2.o(cyb.v0(null, cyb.X6, false), (int) (wz5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + wz5Var.a2, getMeasuredWidth(), view.getY() + wz5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bn9 bn9Var = this.s;
        if (bn9Var != null) {
            ((joc) bn9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new bn9(view);
        }
    }
}
