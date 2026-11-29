package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class fm0 extends owd {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final jm0 c;

    public fm0(jm0 jm0Var) {
        this.c = jm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, f15 f15Var) {
        boolean z;
        jm0 jm0Var = this.c;
        im0 im0Var = jm0Var.S;
        int i = jm0Var.c;
        if (i != 0) {
            int p1 = brb.p1(i / 255.0f, jm0Var.y);
            if (Color.alpha(jm0Var.x) > 0 && i == 255) {
                float f = jm0Var.X;
                if (f > 0.0f) {
                    float f2 = jm0Var.V;
                    float f3 = jm0Var.W;
                    int p12 = brb.p1(f, jm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, p12);
                    im0Var.d(canvas, paint, jm0Var.U);
                }
            }
            Rect rect = im0Var.m;
            float f4 = rect.left;
            float f5 = jm0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = jm0Var.e;
            float f9 = f7 + f8;
            float f10 = rect.right;
            float f11 = f10 + f5;
            float f12 = rect.bottom;
            float f13 = f12 + f8;
            if (i != 255) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                canvas.saveLayerAlpha(f4, f7, f10, f12, i);
            }
            canvas.save();
            canvas.clipPath(im0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            f15Var.e(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(p1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(p1);
                im0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
