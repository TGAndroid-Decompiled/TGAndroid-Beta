package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class fo0 extends yhe {
    public NinePatchDrawable d;
    public long e;
    public final io0 g;
    public final zyb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public fo0(io0 io0Var) {
        this.g = io0Var;
    }

    @Override
    public final void b(Canvas canvas, cb5 cb5Var) {
        int i;
        cb5 w = io0.w(cb5Var);
        io0 io0Var = this.g;
        if (Color.alpha(io0Var.y) != 255 && (w instanceof hb5)) {
            i = ((hb5) w).b;
        } else {
            i = 0;
        }
        c(canvas, or2.l(io0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        io0 io0Var = this.g;
        ho0 ho0Var = io0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(io0Var.x) == 0) {
            return;
        }
        if (ho0Var.e()) {
            float f = io0Var.c / 255.0f;
            int q1 = l8c.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = l8c.q1(f * io0Var.a0, io0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(io0Var.Y, 0.0f, io0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(ho0Var.k, paint);
            return;
        }
        zyb zybVar = this.a;
        zybVar.a = 0L;
        zybVar.b = false;
        zybVar.a(i);
        zybVar.a(io0Var.x);
        for (float f2 : ho0Var.b) {
            zybVar.c(f2);
        }
        zybVar.c(io0Var.Y);
        zybVar.c(0.0f);
        zybVar.c(io0Var.Z);
        if (zybVar.b) {
            j = -1;
        } else {
            j = zybVar.a;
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
            NinePatchDrawable b = fjf.b(this.f, i, ho0Var.b, io0Var.Y, io0Var.x, io0Var.Z, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = ho0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(io0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
