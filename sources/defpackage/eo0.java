package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class eo0 extends wge {
    public NinePatchDrawable d;
    public long e;
    public final ho0 g;
    public final txb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public eo0(ho0 ho0Var) {
        this.g = ho0Var;
    }

    @Override
    public final void b(Canvas canvas, ab5 ab5Var) {
        int i;
        ab5 w = ho0.w(ab5Var);
        ho0 ho0Var = this.g;
        if (Color.alpha(ho0Var.y) != 255 && (w instanceof fb5)) {
            i = ((fb5) w).b;
        } else {
            i = 0;
        }
        c(canvas, mr2.l(ho0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        ho0 ho0Var = this.g;
        go0 go0Var = ho0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(ho0Var.x) == 0) {
            return;
        }
        if (go0Var.e()) {
            float f = ho0Var.c / 255.0f;
            int q1 = d7c.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = d7c.q1(f * ho0Var.a0, ho0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(ho0Var.Y, 0.0f, ho0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(go0Var.k, paint);
            return;
        }
        txb txbVar = this.a;
        txbVar.a = 0L;
        txbVar.b = false;
        txbVar.a(i);
        txbVar.a(ho0Var.x);
        for (float f2 : go0Var.b) {
            txbVar.c(f2);
        }
        txbVar.c(ho0Var.Y);
        txbVar.c(0.0f);
        txbVar.c(ho0Var.Z);
        if (txbVar.b) {
            j = -1;
        } else {
            j = txbVar.a;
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
            NinePatchDrawable b = xhf.b(this.f, i, go0Var.b, ho0Var.Y, ho0Var.x, ho0Var.Z, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = go0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(ho0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
