package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class em0 extends e0e {
    public NinePatchDrawable d;
    public long e;
    public final hm0 g;
    public final nkb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public em0(hm0 hm0Var) {
        this.g = hm0Var;
    }

    @Override
    public final void b(Canvas canvas, x25 x25Var) {
        int i;
        x25 w = hm0.w(x25Var);
        hm0 hm0Var = this.g;
        if (Color.alpha(hm0Var.y) != 255 && (w instanceof z25)) {
            i = ((z25) w).b;
        } else {
            i = 0;
        }
        c(canvas, mo2.k(hm0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        hm0 hm0Var = this.g;
        gm0 gm0Var = hm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(hm0Var.x) == 0) {
            return;
        }
        if (gm0Var.e()) {
            float f = hm0Var.c / 255.0f;
            int p1 = wtb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = wtb.p1(f * hm0Var.X, hm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(hm0Var.V, 0.0f, hm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(gm0Var.k, paint);
            return;
        }
        nkb nkbVar = this.a;
        nkbVar.a = 0L;
        nkbVar.b = false;
        nkbVar.a(i);
        nkbVar.a(hm0Var.x);
        for (float f2 : gm0Var.b) {
            nkbVar.c(f2);
        }
        nkbVar.c(hm0Var.V);
        nkbVar.c(0.0f);
        nkbVar.c(hm0Var.W);
        if (nkbVar.b) {
            j = -1;
        } else {
            j = nkbVar.a;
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
            NinePatchDrawable b = h1f.b(this.f, i, gm0Var.b, hm0Var.V, hm0Var.x, hm0Var.W, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = gm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(hm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
