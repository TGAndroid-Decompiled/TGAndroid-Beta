package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class im0 extends z1e {
    public NinePatchDrawable d;
    public long e;
    public final lm0 g;
    public final imb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public im0(lm0 lm0Var) {
        this.g = lm0Var;
    }

    @Override
    public final void b(Canvas canvas, l35 l35Var) {
        int i;
        l35 w = lm0.w(l35Var);
        lm0 lm0Var = this.g;
        if (Color.alpha(lm0Var.y) != 255 && (w instanceof n35)) {
            i = ((n35) w).b;
        } else {
            i = 0;
        }
        c(canvas, qo2.k(lm0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        lm0 lm0Var = this.g;
        km0 km0Var = lm0Var.T;
        if (Color.alpha(i) == 0 && Color.alpha(lm0Var.x) == 0) {
            return;
        }
        if (km0Var.e()) {
            float f = lm0Var.c / 255.0f;
            int r1 = svb.r1(f, i);
            Paint paint = this.b;
            paint.setColor(r1);
            int r12 = svb.r1(f * lm0Var.Z, lm0Var.x);
            if (Color.alpha(r12) != 0) {
                paint.setShadowLayer(lm0Var.W, lm0Var.X, lm0Var.Y, r12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(km0Var.k, paint);
            return;
        }
        imb imbVar = this.a;
        imbVar.a = 0L;
        imbVar.b = false;
        imbVar.a(i);
        imbVar.a(lm0Var.x);
        for (float f2 : km0Var.b) {
            imbVar.c(f2);
        }
        imbVar.c(lm0Var.W);
        imbVar.c(lm0Var.X);
        imbVar.c(lm0Var.Y);
        if (imbVar.b) {
            j = -1;
        } else {
            j = imbVar.a;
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
            NinePatchDrawable b = e3f.b(this.f, i, km0Var.b, lm0Var.W, lm0Var.x, lm0Var.X, lm0Var.Y, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = km0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(lm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
