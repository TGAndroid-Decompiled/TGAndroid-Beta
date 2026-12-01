package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ew5 extends bhc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public is9 s;
    public final mw5 w;

    public ew5(mw5 mw5Var, Context context) {
        super(mw5Var, context);
        this.w = mw5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mw5 mw5Var = this.w;
        mw5Var.L1.setTranslationY(gl.M(64.0f) + gl.M(6.0f) + (mw5Var.t1 - mw5Var.r0));
        float f = mw5Var.e2 + mw5Var.k2;
        a8b a8bVar = mw5Var.p1;
        if (a8bVar.getVisibility() != 0) {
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
        a8bVar.setTranslationY(mw5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mw5 mw5Var = this.w;
        if (view == mw5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - gl.M(4.0f), getMeasuredWidth(), view.getY() + mw5Var.a2 + 1.0f);
            canvas.drawColor(yn2.o(etb.w0(null, etb.d6, false), (int) (mw5Var.X1 * 255.0f)));
            int o = yn2.o(etb.w0(null, etb.d7, false), (int) (mw5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + mw5Var.a2, getMeasuredWidth(), view.getY() + mw5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        is9 is9Var = this.s;
        if (is9Var != null) {
            ((ijc) is9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new is9(view);
        }
    }
}
