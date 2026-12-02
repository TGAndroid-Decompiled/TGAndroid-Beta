package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class dm0 extends f0e {
    public NinePatchDrawable d;
    public long e;
    public final gm0 g;
    public final nkb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public dm0(gm0 gm0Var) {
        this.g = gm0Var;
    }

    @Override
    public final void b(Canvas canvas, w25 w25Var) {
        int i;
        w25 w = gm0.w(w25Var);
        gm0 gm0Var = this.g;
        if (Color.alpha(gm0Var.y) != 255 && (w instanceof y25)) {
            i = ((y25) w).b;
        } else {
            i = 0;
        }
        c(canvas, lo2.k(gm0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        gm0 gm0Var = this.g;
        fm0 fm0Var = gm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(gm0Var.x) == 0) {
            return;
        }
        if (fm0Var.e()) {
            float f = gm0Var.c / 255.0f;
            int p1 = xtb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = xtb.p1(f * gm0Var.X, gm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(gm0Var.V, 0.0f, gm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(fm0Var.k, paint);
            return;
        }
        nkb nkbVar = this.a;
        nkbVar.a = 0L;
        nkbVar.b = false;
        nkbVar.a(i);
        nkbVar.a(gm0Var.x);
        for (float f2 : fm0Var.b) {
            nkbVar.c(f2);
        }
        nkbVar.c(gm0Var.V);
        nkbVar.c(0.0f);
        nkbVar.c(gm0Var.W);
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
            NinePatchDrawable b = i1f.b(this.f, i, fm0Var.b, gm0Var.V, gm0Var.x, gm0Var.W, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = fm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(gm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
