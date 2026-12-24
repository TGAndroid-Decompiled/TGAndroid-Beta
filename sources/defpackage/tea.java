package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class tea extends View {
    public sea a;
    public final io b;
    public final io0 c;
    public pm9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final uea s;

    public tea(uea ueaVar, Context context) {
        super(context);
        this.s = ueaVar;
        this.b = new io(this, 0L, 260L, m93.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        anf.a(this);
        ko0 ko0Var = ueaVar.w;
        if (ko0Var != null) {
            io0 c = ko0Var.c(this, null, false);
            c.q(ueaVar.x);
            c.v(cn.M(5.0f));
            c.s = false;
            go0 go0Var = c.k0;
            if (go0Var != null) {
                go0Var.g(false);
            }
            j19.s(c, cn.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        sea seaVar = this.a;
        if (seaVar != null) {
            seaVar.o = z;
            io ioVar = this.b;
            if (z2) {
                seaVar.h = seaVar.M;
                seaVar.f = seaVar.N;
                seaVar.g = seaVar.O;
                ioVar.f(true, 0.0f);
            } else {
                ioVar.f(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.r) {
            sea seaVar = this.a;
            if (seaVar != null) {
                seaVar.a();
            }
            this.r = true;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            sea seaVar = this.a;
            if (seaVar != null) {
                seaVar.b();
            }
            this.r = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        uea ueaVar = this.s;
        Paint paint = ueaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        sea seaVar = this.a;
        int i2 = seaVar.A;
        int i3 = (height - i2) / 2;
        io0 io0Var = this.c;
        if (io0Var != null) {
            Rect rect = cn.Q;
            rect.set(width, i3, seaVar.z + width, i2 + i3);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                qm9.h(rectF2, rectF, this.f);
            }
            rect.inset(-cn.M(4.0f), -cn.M(4.0f));
            rect.right = cn.M(1.0f) + rect.right;
            io0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            io0Var.draw(canvas);
            h8c h8cVar = ueaVar.c;
            if (h8cVar == null ? l8c.I.o() : h8cVar.a()) {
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
        int M2 = cn.M(8.67f);
        sea seaVar = this.a;
        if (seaVar != null) {
            M = seaVar.z;
        } else {
            M = cn.M(44.33f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2 + M, 1073741824), i2);
    }
}
