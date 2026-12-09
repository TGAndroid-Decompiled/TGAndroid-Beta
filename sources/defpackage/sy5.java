package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class sy5 extends lkc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public kv9 s;
    public final az5 w;

    public sy5(az5 az5Var, Context context) {
        super(az5Var, context);
        this.w = az5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        az5 az5Var = this.w;
        az5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (az5Var.t1 - az5Var.r0));
        float f = az5Var.e2 + az5Var.k2;
        kbb kbbVar = az5Var.p1;
        if (kbbVar.getVisibility() != 0) {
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
        kbbVar.setTranslationY(az5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        az5 az5Var = this.w;
        if (view == az5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + az5Var.a2 + 1.0f);
            canvas.drawColor(vo2.o(nwb.x0(null, nwb.d6, false), (int) (az5Var.X1 * 255.0f)));
            int o = vo2.o(nwb.x0(null, nwb.d7, false), (int) (az5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + az5Var.a2, getMeasuredWidth(), view.getY() + az5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kv9 kv9Var = this.s;
        if (kv9Var != null) {
            ((smc) kv9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new kv9(view);
        }
    }
}
