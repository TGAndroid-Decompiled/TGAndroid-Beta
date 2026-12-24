package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class eo0 extends yhe {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final io0 c;

    public eo0(io0 io0Var) {
        this.c = io0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, cb5 cb5Var) {
        boolean z;
        io0 io0Var = this.c;
        ho0 ho0Var = io0Var.V;
        int i = io0Var.c;
        if (i != 0) {
            int q1 = l8c.q1(i / 255.0f, io0Var.y);
            if (Color.alpha(io0Var.x) > 0 && i == 255) {
                float f = io0Var.a0;
                if (f > 0.0f) {
                    float f2 = io0Var.Y;
                    float f3 = io0Var.Z;
                    int q12 = l8c.q1(f, io0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    ho0Var.d(canvas, paint, io0Var.X);
                }
            }
            Rect rect = ho0Var.m;
            float f4 = rect.left;
            float f5 = io0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = io0Var.e;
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
            canvas.clipPath(ho0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            cb5Var.h(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                ho0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
