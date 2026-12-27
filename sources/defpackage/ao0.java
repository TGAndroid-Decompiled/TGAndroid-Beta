package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ao0 extends l1g {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final eo0 c;

    public ao0(eo0 eo0Var) {
        this.c = eo0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, wa5 wa5Var) {
        boolean z;
        eo0 eo0Var = this.c;
        do0 do0Var = eo0Var.V;
        int i = eo0Var.c;
        if (i != 0) {
            int q1 = ord.q1(i / 255.0f, eo0Var.y);
            if (Color.alpha(eo0Var.x) > 0 && i == 255) {
                float f = eo0Var.a0;
                if (f > 0.0f) {
                    float f2 = eo0Var.Y;
                    float f3 = eo0Var.Z;
                    int q12 = ord.q1(f, eo0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    do0Var.d(canvas, paint, eo0Var.X);
                }
            }
            Rect rect = do0Var.m;
            float f4 = rect.left;
            float f5 = eo0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = eo0Var.e;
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
            canvas.clipPath(do0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            wa5Var.h(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                do0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
