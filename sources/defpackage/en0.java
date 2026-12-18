package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class en0 extends ife {
    public NinePatchDrawable d;
    public long e;
    public final hn0 g;
    public final xwb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public en0(hn0 hn0Var) {
        this.g = hn0Var;
    }

    @Override
    public final void b(Canvas canvas, t95 t95Var) {
        int i;
        t95 w = hn0.w(t95Var);
        hn0 hn0Var = this.g;
        if (Color.alpha(hn0Var.y) != 255 && (w instanceof y95)) {
            i = ((y95) w).b;
        } else {
            i = 0;
        }
        c(canvas, lq2.k(hn0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        hn0 hn0Var = this.g;
        gn0 gn0Var = hn0Var.W;
        if (Color.alpha(i) == 0 && Color.alpha(hn0Var.x) == 0) {
            return;
        }
        if (gn0Var.e()) {
            float f = hn0Var.c / 255.0f;
            int p1 = j6c.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = j6c.p1(f * hn0Var.c0, hn0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(hn0Var.Z, hn0Var.a0, hn0Var.b0, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(gn0Var.k, paint);
            return;
        }
        xwb xwbVar = this.a;
        xwbVar.a = 0L;
        xwbVar.b = false;
        xwbVar.a(i);
        xwbVar.a(hn0Var.x);
        for (float f2 : gn0Var.b) {
            xwbVar.c(f2);
        }
        xwbVar.c(hn0Var.Z);
        xwbVar.c(hn0Var.a0);
        xwbVar.c(hn0Var.b0);
        if (xwbVar.b) {
            j = -1;
        } else {
            j = xwbVar.a;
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
            NinePatchDrawable b = sgf.b(this.f, i, gn0Var.b, hn0Var.Z, hn0Var.x, hn0Var.a0, hn0Var.b0, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = gn0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(hn0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
