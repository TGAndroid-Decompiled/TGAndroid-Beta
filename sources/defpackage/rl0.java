package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class rl0 extends bzd {
    public NinePatchDrawable d;
    public long e;
    public final ul0 g;
    public final qjb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public rl0(ul0 ul0Var) {
        this.g = ul0Var;
    }

    @Override
    public final void b(Canvas canvas, b25 b25Var) {
        int i;
        b25 w = ul0.w(b25Var);
        ul0 ul0Var = this.g;
        if (Color.alpha(ul0Var.y) != 255 && (w instanceof d25)) {
            i = ((d25) w).b;
        } else {
            i = 0;
        }
        c(canvas, yn2.k(ul0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        ul0 ul0Var = this.g;
        tl0 tl0Var = ul0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(ul0Var.x) == 0) {
            return;
        }
        if (tl0Var.e()) {
            float f = ul0Var.c / 255.0f;
            int p1 = zsb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = zsb.p1(f * ul0Var.X, ul0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(ul0Var.V, 0.0f, ul0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(tl0Var.k, paint);
            return;
        }
        qjb qjbVar = this.a;
        qjbVar.a = 0L;
        qjbVar.b = false;
        qjbVar.a(i);
        qjbVar.a(ul0Var.x);
        for (float f2 : tl0Var.b) {
            qjbVar.c(f2);
        }
        qjbVar.c(ul0Var.V);
        qjbVar.c(0.0f);
        qjbVar.c(ul0Var.W);
        if (qjbVar.b) {
            j = -1;
        } else {
            j = qjbVar.a;
        }
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            if (Color.alpha(i) == 255) {
                i2 = i;
            } else {
                i2 = 1;
            }
            NinePatchDrawable b = g0f.b(this.f, i, tl0Var.b, ul0Var.V, ul0Var.x, ul0Var.W, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = tl0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(ul0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
