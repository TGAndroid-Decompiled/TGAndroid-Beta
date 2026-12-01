package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class fw5 extends ygc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public gs9 s;
    public final nw5 w;

    public fw5(nw5 nw5Var, Context context) {
        super(nw5Var, context);
        this.w = nw5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nw5 nw5Var = this.w;
        nw5Var.L1.setTranslationY(gl.M(64.0f) + gl.M(6.0f) + (nw5Var.t1 - nw5Var.r0));
        float f = nw5Var.e2 + nw5Var.k2;
        z7b z7bVar = nw5Var.p1;
        if (z7bVar.getVisibility() != 0) {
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
        z7bVar.setTranslationY(nw5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nw5 nw5Var = this.w;
        if (view == nw5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - gl.M(4.0f), getMeasuredWidth(), view.getY() + nw5Var.a2 + 1.0f);
            canvas.drawColor(yn2.o(ctb.w0(null, ctb.d6, false), (int) (nw5Var.X1 * 255.0f)));
            int o = yn2.o(ctb.w0(null, ctb.d7, false), (int) (nw5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + nw5Var.a2, getMeasuredWidth(), view.getY() + nw5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gs9 gs9Var = this.s;
        if (gs9Var != null) {
            ((fjc) gs9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new gs9(view);
        }
    }
}
