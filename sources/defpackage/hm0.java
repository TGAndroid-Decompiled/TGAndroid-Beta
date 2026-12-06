package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class hm0 extends z1e {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final lm0 c;

    public hm0(lm0 lm0Var) {
        this.c = lm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, l35 l35Var) {
        boolean z;
        lm0 lm0Var = this.c;
        km0 km0Var = lm0Var.T;
        int i = lm0Var.c;
        if (i != 0) {
            int r1 = svb.r1(i / 255.0f, lm0Var.y);
            if (Color.alpha(lm0Var.x) > 0 && i == 255) {
                float f = lm0Var.Z;
                if (f > 0.0f) {
                    float f2 = lm0Var.W;
                    float f3 = lm0Var.X;
                    float f4 = lm0Var.Y;
                    int r12 = svb.r1(f, lm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, f3, f4, r12);
                    km0Var.d(canvas, paint, lm0Var.V);
                }
            }
            Rect rect = km0Var.m;
            float f5 = rect.left;
            float f6 = lm0Var.d;
            float f7 = f5 + f6;
            float f8 = rect.top;
            float f9 = lm0Var.e;
            float f10 = f8 + f9;
            float f11 = rect.right;
            float f12 = f11 + f6;
            float f13 = rect.bottom;
            float f14 = f13 + f9;
            if (i != 255) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                canvas.saveLayerAlpha(f5, f8, f11, f13, i);
            }
            canvas.save();
            canvas.clipPath(km0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f7, -f10);
            l35Var.B(f7, f10, f12, f14, canvas);
            canvas.restore();
            if (Color.alpha(r1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(r1);
                km0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
