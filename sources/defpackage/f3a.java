package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class f3a extends View {
    public e3a a;
    public final um b;
    public final hm0 c;
    public nb9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final g3a s;

    public f3a(g3a g3aVar, Context context) {
        super(context);
        this.s = g3aVar;
        this.b = new um(this, 0L, 260L, j63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        x6f.a(this);
        jm0 jm0Var = g3aVar.w;
        if (jm0Var != null) {
            hm0 c = jm0Var.c(this, null, false);
            c.q(g3aVar.x);
            c.v(pl.M(5.0f));
            c.s = false;
            fm0 fm0Var = c.h0;
            if (fm0Var != null) {
                fm0Var.g(false);
            }
            xq8.r(c, pl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        e3a e3aVar = this.a;
        if (e3aVar != null) {
            e3aVar.o = z;
            um umVar = this.b;
            if (z2) {
                e3aVar.h = e3aVar.M;
                e3aVar.f = e3aVar.N;
                e3aVar.g = e3aVar.O;
                umVar.e(true, 0.0f);
            } else {
                umVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            e3a e3aVar = this.a;
            if (e3aVar != null) {
                e3aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            e3a e3aVar = this.a;
            if (e3aVar != null) {
                e3aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        g3a g3aVar = this.s;
        Paint paint = g3aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        e3a e3aVar = this.a;
        int i2 = e3aVar.A;
        int i3 = (height - i2) / 2;
        hm0 hm0Var = this.c;
        if (hm0Var != null) {
            Rect rect = pl.Q;
            rect.set(width, i3, e3aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                ob9.h(rectF2, rectF, this.f);
            }
            rect.inset(-pl.M(4.0f), -pl.M(4.0f));
            rect.right = pl.M(1.0f) + rect.right;
            hm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            hm0Var.draw(canvas);
            hvb hvbVar = g3aVar.c;
            if (hvbVar == null ? lvb.I.o() : hvbVar.b()) {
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
        int M2 = pl.M(8.67f);
        e3a e3aVar = this.a;
        if (e3aVar != null) {
            M = e3aVar.z;
        } else {
            M = pl.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
