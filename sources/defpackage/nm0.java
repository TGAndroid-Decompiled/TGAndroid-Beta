package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class nm0 extends r7e {
    public NinePatchDrawable d;
    public long e;
    public final qm0 g;
    public final erb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public nm0(qm0 qm0Var) {
        this.g = qm0Var;
    }

    @Override
    public final void b(Canvas canvas, p55 p55Var) {
        int i;
        p55 w = qm0.w(p55Var);
        qm0 qm0Var = this.g;
        if (Color.alpha(qm0Var.y) != 255 && (w instanceof u55)) {
            i = ((u55) w).b;
        } else {
            i = 0;
        }
        c(canvas, fp2.l(qm0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        qm0 qm0Var = this.g;
        pm0 pm0Var = qm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(qm0Var.x) == 0) {
            return;
        }
        if (pm0Var.e()) {
            float f = qm0Var.c / 255.0f;
            int p1 = p0c.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = p0c.p1(f * qm0Var.X, qm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(qm0Var.V, 0.0f, qm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(pm0Var.k, paint);
            return;
        }
        erb erbVar = this.a;
        erbVar.a = 0L;
        erbVar.b = false;
        erbVar.a(i);
        erbVar.a(qm0Var.x);
        for (float f2 : pm0Var.b) {
            erbVar.c(f2);
        }
        erbVar.c(qm0Var.V);
        erbVar.c(0.0f);
        erbVar.c(qm0Var.W);
        if (erbVar.b) {
            j = -1;
        } else {
            j = erbVar.a;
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
            NinePatchDrawable b = f9f.b(this.f, i, pm0Var.b, qm0Var.V, qm0Var.x, qm0Var.W, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = pm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(qm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
