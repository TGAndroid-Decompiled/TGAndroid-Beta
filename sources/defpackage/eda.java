package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class eda extends View {
    public dda a;
    public final hn b;
    public final hn0 c;
    public vk9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final fda s;

    public eda(fda fdaVar, Context context) {
        super(context);
        this.s = fdaVar;
        this.b = new hn(this, 0L, 260L, i83.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        nkf.a(this);
        jn0 jn0Var = fdaVar.w;
        if (jn0Var != null) {
            hn0 c = jn0Var.c(this, null, false);
            c.q(fdaVar.x);
            c.v(cm.M(5.0f));
            c.s = false;
            fn0 fn0Var = c.m0;
            if (fn0Var != null) {
                fn0Var.g(false);
            }
            wz8.s(c, cm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        dda ddaVar = this.a;
        if (ddaVar != null) {
            ddaVar.o = z;
            hn hnVar = this.b;
            if (z2) {
                ddaVar.h = ddaVar.M;
                ddaVar.f = ddaVar.N;
                ddaVar.g = ddaVar.O;
                hnVar.e(true, 0.0f);
            } else {
                hnVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            dda ddaVar = this.a;
            if (ddaVar != null) {
                ddaVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            dda ddaVar = this.a;
            if (ddaVar != null) {
                ddaVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        fda fdaVar = this.s;
        Paint paint = fdaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        dda ddaVar = this.a;
        int i2 = ddaVar.A;
        int i3 = (height - i2) / 2;
        hn0 hn0Var = this.c;
        if (hn0Var != null) {
            Rect rect = cm.Q;
            rect.set(width, i3, ddaVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                wk9.h(rectF2, rectF, this.f);
            }
            rect.inset(-cm.M(4.0f), -cm.M(4.0f));
            rect.right = cm.M(1.0f) + rect.right;
            hn0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            hn0Var.draw(canvas);
            f6c f6cVar = fdaVar.c;
            if (f6cVar == null ? j6c.I.o() : f6cVar.a()) {
                i = 687865855;
            } else {
                i = -1;
            }
            paint.setColor(i);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i3, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2 = cm.M(8.67f);
        dda ddaVar = this.a;
        if (ddaVar != null) {
            M = ddaVar.z;
        } else {
            M = cm.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
