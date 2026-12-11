package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class c4a extends View {
    public b4a a;
    public final fn b;
    public final rm0 c;
    public sc9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final d4a s;

    public c4a(d4a d4aVar, Context context) {
        super(context);
        this.s = d4aVar;
        this.b = new fn(this, 0L, 260L, r63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        n7f.a(this);
        tm0 tm0Var = d4aVar.w;
        if (tm0Var != null) {
            rm0 c = tm0Var.c(this, null, false);
            c.q(d4aVar.x);
            c.v(am.M(5.0f));
            c.s = false;
            pm0 pm0Var = c.j0;
            if (pm0Var != null) {
                pm0Var.g(false);
            }
            zr8.r(c, am.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        b4a b4aVar = this.a;
        if (b4aVar != null) {
            b4aVar.o = z;
            fn fnVar = this.b;
            if (z2) {
                b4aVar.h = b4aVar.M;
                b4aVar.f = b4aVar.N;
                b4aVar.g = b4aVar.O;
                fnVar.e(true, 0.0f);
            } else {
                fnVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            b4a b4aVar = this.a;
            if (b4aVar != null) {
                b4aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            b4a b4aVar = this.a;
            if (b4aVar != null) {
                b4aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        d4a d4aVar = this.s;
        Paint paint = d4aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        b4a b4aVar = this.a;
        int i2 = b4aVar.A;
        int i3 = (height - i2) / 2;
        rm0 rm0Var = this.c;
        if (rm0Var != null) {
            Rect rect = am.Q;
            rect.set(width, i3, b4aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                tc9.h(rectF2, rectF, this.f);
            }
            rect.inset(-am.M(4.0f), -am.M(4.0f));
            rect.right = am.M(1.0f) + rect.right;
            rm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            rm0Var.draw(canvas);
            ewb ewbVar = d4aVar.c;
            if (ewbVar == null ? jwb.I.o() : ewbVar.b()) {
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
        int M2 = am.M(8.67f);
        b4a b4aVar = this.a;
        if (b4aVar != null) {
            M = b4aVar.z;
        } else {
            M = am.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
