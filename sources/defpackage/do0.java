package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class do0 extends wge {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final ho0 c;

    public do0(ho0 ho0Var) {
        this.c = ho0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, ab5 ab5Var) {
        boolean z;
        ho0 ho0Var = this.c;
        go0 go0Var = ho0Var.V;
        int i = ho0Var.c;
        if (i != 0) {
            int q1 = d7c.q1(i / 255.0f, ho0Var.y);
            if (Color.alpha(ho0Var.x) > 0 && i == 255) {
                float f = ho0Var.a0;
                if (f > 0.0f) {
                    float f2 = ho0Var.Y;
                    float f3 = ho0Var.Z;
                    int q12 = d7c.q1(f, ho0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    go0Var.d(canvas, paint, ho0Var.X);
                }
            }
            Rect rect = go0Var.m;
            float f4 = rect.left;
            float f5 = ho0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = ho0Var.e;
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
            canvas.clipPath(go0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            ab5Var.h(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                go0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
