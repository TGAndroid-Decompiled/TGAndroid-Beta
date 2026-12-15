package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class lz5 extends ulc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public ym9 s;
    public final uz5 w;

    public lz5(uz5 uz5Var, Context context) {
        super(uz5Var, context);
        this.w = uz5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        uz5 uz5Var = this.w;
        uz5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (uz5Var.t1 - uz5Var.r0));
        float f = uz5Var.e2 + uz5Var.k2;
        tcb tcbVar = uz5Var.p1;
        if (tcbVar.getVisibility() != 0) {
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
        tcbVar.setTranslationY(uz5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uz5 uz5Var = this.w;
        if (view == uz5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + uz5Var.a2 + 1.0f);
            canvas.drawColor(hp2.o(vxb.v0(null, vxb.X5, false), (int) (uz5Var.X1 * 255.0f)));
            int o = hp2.o(vxb.v0(null, vxb.X6, false), (int) (uz5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + uz5Var.a2, getMeasuredWidth(), view.getY() + uz5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ym9 ym9Var = this.s;
        if (ym9Var != null) {
            ((coc) ym9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new ym9(view);
        }
    }
}
