package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class l5a extends View {
    public k5a a;
    public final gn b;
    public final rm0 c;
    public yd9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final m5a s;

    public l5a(m5a m5aVar, Context context) {
        super(context);
        this.s = m5aVar;
        this.b = new gn(this, 0L, 260L, f73.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        t9f.a(this);
        tm0 tm0Var = m5aVar.w;
        if (tm0Var != null) {
            rm0 c = tm0Var.c(this, null, false);
            c.q(m5aVar.x);
            c.v(bm.M(5.0f));
            c.s = false;
            pm0 pm0Var = c.j0;
            if (pm0Var != null) {
                pm0Var.g(false);
            }
            dt8.s(c, bm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        k5a k5aVar = this.a;
        if (k5aVar != null) {
            k5aVar.o = z;
            gn gnVar = this.b;
            if (z2) {
                k5aVar.h = k5aVar.M;
                k5aVar.f = k5aVar.N;
                k5aVar.g = k5aVar.O;
                gnVar.e(true, 0.0f);
            } else {
                gnVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            k5a k5aVar = this.a;
            if (k5aVar != null) {
                k5aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            k5a k5aVar = this.a;
            if (k5aVar != null) {
                k5aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        m5a m5aVar = this.s;
        Paint paint = m5aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        k5a k5aVar = this.a;
        int i2 = k5aVar.A;
        int i3 = (height - i2) / 2;
        rm0 rm0Var = this.c;
        if (rm0Var != null) {
            Rect rect = bm.Q;
            rect.set(width, i3, k5aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                zd9.h(rectF2, rectF, this.f);
            }
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            rect.right = bm.M(1.0f) + rect.right;
            rm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            rm0Var.draw(canvas);
            ayb aybVar = m5aVar.c;
            if (aybVar == null ? eyb.I.o() : aybVar.a()) {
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
        int M2 = bm.M(8.67f);
        k5a k5aVar = this.a;
        if (k5aVar != null) {
            M = k5aVar.z;
        } else {
            M = bm.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
