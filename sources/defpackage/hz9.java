package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class hz9 extends View {
    public gz9 a;
    public final mn b;
    public final jm0 c;
    public l79 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final iz9 s;

    public hz9(iz9 iz9Var, Context context) {
        super(context);
        this.s = iz9Var;
        this.b = new mn(this, 0L, 260L, r53.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        s1f.a(this);
        lm0 lm0Var = iz9Var.w;
        if (lm0Var != null) {
            jm0 c = lm0Var.c(this, null, false);
            c.q(iz9Var.x);
            c.v(hm.L(5.0f));
            c.s = false;
            hm0 hm0Var = c.h0;
            if (hm0Var != null) {
                hm0Var.g(false);
            }
            um8.r(c, hm.L(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        gz9 gz9Var = this.a;
        if (gz9Var != null) {
            gz9Var.o = z;
            mn mnVar = this.b;
            if (z2) {
                gz9Var.h = gz9Var.M;
                gz9Var.f = gz9Var.N;
                gz9Var.g = gz9Var.O;
                mnVar.e(true, 0.0f);
            } else {
                mnVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            gz9 gz9Var = this.a;
            if (gz9Var != null) {
                gz9Var.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            gz9 gz9Var = this.a;
            if (gz9Var != null) {
                gz9Var.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        iz9 iz9Var = this.s;
        Paint paint = iz9Var.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        gz9 gz9Var = this.a;
        int i2 = gz9Var.A;
        int i3 = (height - i2) / 2;
        jm0 jm0Var = this.c;
        if (jm0Var != null) {
            Rect rect = hm.Q;
            rect.set(width, i3, gz9Var.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                m79.h(rectF2, rectF, this.f);
            }
            rect.inset(-hm.L(4.0f), -hm.L(4.0f));
            rect.right = hm.L(1.0f) + rect.right;
            jm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            jm0Var.draw(canvas);
            wqb wqbVar = iz9Var.c;
            if (wqbVar == null ? brb.I.o() : wqbVar.a()) {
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
        int L;
        int L2 = hm.L(8.67f);
        gz9 gz9Var = this.a;
        if (gz9Var != null) {
            L = gz9Var.z;
        } else {
            L = hm.L(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(L2 + L, 1073741824), i2);
    }
}
