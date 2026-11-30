package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class f0a extends View {
    public e0a a;
    public final mm b;
    public final jl0 c;
    public k89 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final g0a s;

    public f0a(g0a g0aVar, Context context) {
        super(context);
        this.s = g0aVar;
        this.b = new mm(this, 0L, 260L, v43.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        c3f.a(this);
        ll0 ll0Var = g0aVar.w;
        if (ll0Var != null) {
            jl0 c = ll0Var.c(this, null, false);
            c.q(g0aVar.x);
            c.v(hl.M(5.0f));
            c.s = false;
            hl0 hl0Var = c.h0;
            if (hl0Var != null) {
                hl0Var.g(false);
            }
            tn8.r(c, hl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        e0a e0aVar = this.a;
        if (e0aVar != null) {
            e0aVar.o = z;
            mm mmVar = this.b;
            if (z2) {
                e0aVar.h = e0aVar.M;
                e0aVar.f = e0aVar.N;
                e0aVar.g = e0aVar.O;
                mmVar.e(true, 0.0f);
            } else {
                mmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            e0a e0aVar = this.a;
            if (e0aVar != null) {
                e0aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            e0a e0aVar = this.a;
            if (e0aVar != null) {
                e0aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        g0a g0aVar = this.s;
        Paint paint = g0aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        e0a e0aVar = this.a;
        int i2 = e0aVar.A;
        int i3 = (height - i2) / 2;
        jl0 jl0Var = this.c;
        if (jl0Var != null) {
            Rect rect = hl.Q;
            rect.set(width, i3, e0aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                l89.h(rectF2, rectF, this.f);
            }
            rect.inset(-hl.M(4.0f), -hl.M(4.0f));
            rect.right = hl.M(1.0f) + rect.right;
            jl0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            jl0Var.draw(canvas);
            trb trbVar = g0aVar.c;
            if (trbVar == null ? xrb.I.o() : trbVar.a()) {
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
        int M2 = hl.M(8.67f);
        e0a e0aVar = this.a;
        if (e0aVar != null) {
            M = e0aVar.z;
        } else {
            M = hl.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
