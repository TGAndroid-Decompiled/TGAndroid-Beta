package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class q3a extends View {
    public p3a a;
    public final zm b;
    public final lm0 c;
    public wb9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final r3a s;

    public q3a(r3a r3aVar, Context context) {
        super(context);
        this.s = r3aVar;
        this.b = new zm(this, 0L, 260L, n63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        b7f.a(this);
        nm0 nm0Var = r3aVar.w;
        if (nm0Var != null) {
            lm0 c = nm0Var.c(this, null, false);
            c.q(r3aVar.x);
            c.v(ul.M(5.0f));
            c.s = false;
            jm0 jm0Var = c.j0;
            if (jm0Var != null) {
                jm0Var.g(false);
            }
            er8.r(c, ul.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        p3a p3aVar = this.a;
        if (p3aVar != null) {
            p3aVar.o = z;
            zm zmVar = this.b;
            if (z2) {
                p3aVar.h = p3aVar.M;
                p3aVar.f = p3aVar.N;
                p3aVar.g = p3aVar.O;
                zmVar.e(true, 0.0f);
            } else {
                zmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            p3a p3aVar = this.a;
            if (p3aVar != null) {
                p3aVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            p3a p3aVar = this.a;
            if (p3aVar != null) {
                p3aVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        r3a r3aVar = this.s;
        Paint paint = r3aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        p3a p3aVar = this.a;
        int i2 = p3aVar.A;
        int i3 = (height - i2) / 2;
        lm0 lm0Var = this.c;
        if (lm0Var != null) {
            Rect rect = ul.Q;
            rect.set(width, i3, p3aVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                xb9.h(rectF2, rectF, this.f);
            }
            rect.inset(-ul.M(4.0f), -ul.M(4.0f));
            rect.right = ul.M(1.0f) + rect.right;
            lm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            lm0Var.draw(canvas);
            nvb nvbVar = r3aVar.c;
            if (nvbVar == null ? svb.I.o() : nvbVar.b()) {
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
        int M2 = ul.M(8.67f);
        p3a p3aVar = this.a;
        if (p3aVar != null) {
            M = p3aVar.z;
        } else {
            M = ul.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
