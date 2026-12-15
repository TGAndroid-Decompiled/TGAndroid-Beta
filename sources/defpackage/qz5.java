package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class qz5 extends gmc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public en9 s;
    public final zz5 w;

    public qz5(zz5 zz5Var, Context context) {
        super(zz5Var, context);
        this.w = zz5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zz5 zz5Var = this.w;
        zz5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (zz5Var.t1 - zz5Var.r0));
        float f = zz5Var.e2 + zz5Var.k2;
        zcb zcbVar = zz5Var.p1;
        if (zcbVar.getVisibility() != 0) {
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
        zcbVar.setTranslationY(zz5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zz5 zz5Var = this.w;
        if (view == zz5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + zz5Var.a2 + 1.0f);
            canvas.drawColor(hp2.o(gyb.v0(null, gyb.X5, false), (int) (zz5Var.X1 * 255.0f)));
            int o = hp2.o(gyb.v0(null, gyb.X6, false), (int) (zz5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + zz5Var.a2, getMeasuredWidth(), view.getY() + zz5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en9 en9Var = this.s;
        if (en9Var != null) {
            ((ooc) en9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new en9(view);
        }
    }
}
