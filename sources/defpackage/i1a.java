package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class i1a extends View {
    public h1a a;
    public final lm b;
    public final ul0 c;
    public m99 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final j1a s;

    public i1a(j1a j1aVar, Context context) {
        super(context);
        this.s = j1aVar;
        this.b = new lm(this, 0L, 260L, q53.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        f4f.a(this);
        wl0 wl0Var = j1aVar.w;
        if (wl0Var != null) {
            ul0 c = wl0Var.c(this, null, false);
            c.q(j1aVar.x);
            c.v(gl.M(5.0f));
            c.s = false;
            sl0 sl0Var = c.h0;
            if (sl0Var != null) {
                sl0Var.g(false);
            }
            yo8.r(c, gl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        h1a h1aVar = this.a;
        if (h1aVar != null) {
            h1aVar.o = z;
            lm lmVar = this.b;
            if (z2) {
                h1aVar.h = h1aVar.M;
                h1aVar.f = h1aVar.N;
                h1aVar.g = h1aVar.O;
                lmVar.e(true, 0.0f);
            } else {
                lmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            h1a h1aVar = this.a;
            if (h1aVar != null) {
                h1aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            h1a h1aVar = this.a;
            if (h1aVar != null) {
                h1aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        j1a j1aVar = this.s;
        Paint paint = j1aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        h1a h1aVar = this.a;
        int i2 = h1aVar.A;
        int i3 = (height - i2) / 2;
        ul0 ul0Var = this.c;
        if (ul0Var != null) {
            Rect rect = gl.Q;
            rect.set(width, i3, h1aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                n99.h(rectF2, rectF, this.f);
            }
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            rect.right = gl.M(1.0f) + rect.right;
            ul0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            ul0Var.draw(canvas);
            ysb ysbVar = j1aVar.c;
            if (ysbVar == null ? ctb.I.o() : ysbVar.b()) {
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
        int M2 = gl.M(8.67f);
        h1a h1aVar = this.a;
        if (h1aVar != null) {
            M = h1aVar.z;
        } else {
            M = gl.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
