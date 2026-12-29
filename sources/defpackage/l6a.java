package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class l6a extends View {
    public k6a a;
    public final sn b;
    public final in0 c;
    public af9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final m6a s;

    public l6a(m6a m6aVar, Context context) {
        super(context);
        this.s = m6aVar;
        this.b = new sn(this, 0L, 260L, i63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        u0i.a(this);
        kn0 kn0Var = m6aVar.w;
        if (kn0Var != null) {
            in0 c = kn0Var.c(this, null, false);
            c.q(m6aVar.x);
            c.v(nm.M(5.0f));
            c.s = false;
            gn0 gn0Var = c.k0;
            if (gn0Var != null) {
                gn0Var.g(false);
            }
            nu8.s(c, nm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        k6a k6aVar = this.a;
        if (k6aVar != null) {
            k6aVar.o = z;
            sn snVar = this.b;
            if (z2) {
                k6aVar.h = k6aVar.M;
                k6aVar.f = k6aVar.N;
                k6aVar.g = k6aVar.O;
                snVar.f(true, 0.0f);
            } else {
                snVar.f(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            k6a k6aVar = this.a;
            if (k6aVar != null) {
                k6aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            k6a k6aVar = this.a;
            if (k6aVar != null) {
                k6aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        m6a m6aVar = this.s;
        Paint paint = m6aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        k6a k6aVar = this.a;
        int i2 = k6aVar.A;
        int i3 = (height - i2) / 2;
        in0 in0Var = this.c;
        if (in0Var != null) {
            Rect rect = nm.Q;
            rect.set(width, i3, k6aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                bf9.h(rectF2, rectF, this.f);
            }
            rect.inset(-nm.M(4.0f), -nm.M(4.0f));
            rect.right = nm.M(1.0f) + rect.right;
            in0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            in0Var.draw(canvas);
            ule uleVar = m6aVar.c;
            if (uleVar == null ? yle.I.o() : uleVar.a()) {
                i = 687865855;
            } else {
                i = -1;
            }
            paint.setColor(i);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i3, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2 = nm.M(8.67f);
        k6a k6aVar = this.a;
        if (k6aVar != null) {
            M = k6aVar.z;
        } else {
            M = nm.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
